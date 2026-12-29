package com.app.server.service.impliment;

import com.app.server.dto.request.RegisterRequestDto;
import com.app.server.dto.request.users.ChangeAccountOtpRequestDto;
import com.app.server.dto.request.users.VerifyAccountRequestDto;
import com.app.server.dto.response.CustomResponseDto;
import com.app.server.dto.response.MeResponseDto;
import com.app.server.exception.AppNotFoundException;
import com.app.server.model.User;
import com.app.server.repository.UserRepository;
import com.app.server.service.UserService;
import com.app.server.util.ExternalRequest.ExternalRequest;
import com.app.server.util.ExternalRequest.dto.ExternalRequestDto;
import com.app.server.util.ExternalRequest.dto.Method;
import com.app.server.util.wallet_service_producer.WalletRMQProducer;
import com.app.server.util.wallet_service_producer.dto.response.WalletResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final WalletRMQProducer walletRMQProducer;

    private final ExternalRequest externalRequest;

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

        Map<String, Object> accountData = new HashMap<>();

        ExternalRequestDto req = ExternalRequestDto.builder()
                .url(baseUrl + "/api/v1/users/me")
                .token(accessToken)
                .body(null)
                .method(Method.GET)
                .param(null)
                .build();

        accountData = externalRequest.sendRequest(req);
        WalletResponseDto walletData = walletRMQProducer.getWalletBySub(accountData.get("sub").toString());

        User serviceData =
                findUserBySub(accountData.get("sub").toString());

        return MeResponseDto.builder()
                .sub(accountData.get("sub").toString())
                .accountData(accountData)
                .walletData(walletData.equals(null)? "سرویس در دسترس نیست و یا خاموش میباشد" :walletData.getData())
                .serviceData(serviceData)
                .build();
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