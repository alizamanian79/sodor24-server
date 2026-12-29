package com.app.server.service.impliment;

import com.app.server.dto.request.RegisterRequestDto;
import com.app.server.dto.request.users.ChangeAccountOtpRequestDto;
import com.app.server.dto.request.users.VerifyAccountRequestDto;
import com.app.server.dto.response.CustomResponseDto;
import com.app.server.dto.response.MeResponseDto;
import com.app.server.exception.AppNotFoundException;
import com.app.server.model.User;
import com.app.server.model.companies.Company;
import com.app.server.repository.UserRepository;
import com.app.server.service.UserService;
import com.app.server.util.ExternalRequest.ExternalRequest;
import com.app.server.util.ExternalRequest.dto.ExternalRequestDto;
import com.app.server.util.ExternalRequest.dto.Method;
import com.app.server.util.signature_service_producer.ContractProducer;
import com.app.server.util.signature_service_producer.UserCaProducer;
import com.app.server.util.signature_service_producer.dto.contract.request.UserContractsRequestDto;
import com.app.server.util.signature_service_producer.dto.userCa.request.GetUserCaReportRequestDto;
import com.app.server.util.signature_service_producer.dto.userCa.response.GetUserCaReportResponseDto;
import com.app.server.util.wallet_service_producer.WalletRMQProducer;
import com.app.server.util.wallet_service_producer.dto.response.WalletResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private static final String SERVICE_UNAVAILABLE =
            "سرویس در دسترس نیست و یا خاموش میباشد";

    private final WalletRMQProducer walletRMQProducer;

    private final ExternalRequest externalRequest;

    private final UserCaProducer userCaProducer;

    private final ContractProducer contractProducer;


    @Value("${applications.services.authentication-service.url}")
    private String baseUrl;


    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }


    @Override
    public User findUserBySub(String sub) {
        return userRepository.findUserBySub(sub).orElseThrow(()->new AppNotFoundException("کاربرا پیدا نشد"));
    }

    @Override
    public User createUser(String sub) {
        User createUser=User.builder()
                .sub(sub)
                .walletId(sub)
                .build();
       return userRepository.save(createUser);
    }


    @Override
    public MeResponseDto me(String accessToken) {

        ExternalRequestDto req = ExternalRequestDto.builder()
                .url(baseUrl + "/api/v1/users/me")
                .token(accessToken)
                .method(Method.GET)
                .build();

        Map<String, Object> accountData = externalRequest.sendRequest(req);
        String sub = accountData.get("sub").toString();

        User serviceData = findUserBySub(sub);

        return MeResponseDto.builder()
                .sub(sub)
                .accountData(accountData)
                .walletData(fetchWalletData(sub))
                .serviceData(serviceData)
                .signatureData(fetchUserCaReports(serviceData))
                .build();
    }

    private Object fetchWalletData(String sub) {
        try {
            WalletResponseDto wallet = walletRMQProducer.getWalletBySub(sub);
            if (wallet != null) {
                return wallet.getData();
            }
        } catch (Exception e) {
            log.warn("Wallet service call failed for sub={}", sub, e);
        }
        return SERVICE_UNAVAILABLE;
    }

    private Map<String, Object> fetchUserCaReports(User user) {
        Map<String, Object> reports = new LinkedHashMap<>();

        for (Company company : user.getCompanies()) {
            String companyId = company.getWebsite();
            Object report = null;

            try {
                report = userCaProducer.getUserCaReport(GetUserCaReportRequestDto.builder()
                        .companyId(companyId)
                        .userId(user.getSub())
                        .build());
            } catch (Exception e) {
                log.warn("Signature service call failed for companyId={}", companyId, e);
            }

            reports.put(companyId, report != null ? report : SERVICE_UNAVAILABLE);
        }

        return reports;
    }





    @Override
    public User getUserBySlug(String slug) {
        return userRepository.getUserBySlug(slug).orElseThrow(()->new AppNotFoundException("کاربر با این شناسه پیدا نشد"));

    }


    @Override
    public Map<String,Object> getUserBySlugForCa(String slug,String accessToken) {
    User user = getUserBySlug(slug);

        ExternalRequestDto req =ExternalRequestDto.builder()
            .body(null)
            .url(baseUrl+"/api/v1/users/sub/"+user.getSub())
            .token(accessToken)
            .method(Method.GET)
            .build();
      Map<String,Object> res =  externalRequest.sendRequest(req);

      Map<String,Object> customResponse = new HashMap<>();
      customResponse.put("firstName",res.get("firstName"));
      customResponse.put("lastName",res.get("lastName"));
      customResponse.put("phoneNumber",res.get("phoneNumber"));
      customResponse.put("email",res.get("email"));

    return customResponse;
    }

}