//package com.app.server.service.impliment;
//
//import com.app.server.dto.request.UserCaRequestDto;
//import com.app.server.exception.AppBadRequestException;
//import com.app.server.exception.AppForbiddenException;
//import com.app.server.exception.AppNotFoundException;
//import com.app.server.model.User;
//import com.app.server.model.UserCa;
//import com.app.server.model.companies.CompanyCa;
//import com.app.server.repository.UserCaRepository;
//import com.app.server.repository.companies.CompanyCaRepository;
//import com.app.server.service.CompanyCaService;
//import com.app.server.service.UserCaService;
//import com.app.server.service.UserService;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.nio.charset.StandardCharsets;
//import java.time.LocalDateTime;
//import java.util.Base64;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class UserCaServiceImpl implements UserCaService {
//
//    private final UserCaRepository userCaRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    private final CertificateProducer certificateProducer;
//    private final UserService userService;
//    private final CompanyCaRepository companyCaRepository;
//
//    @Override
//    public List<UserCa> list() {
//        return userCaRepository.findAll();
//    }
//
//    @Override
//    public UserCa getUserCaBySlug(String slug) {
//        UserCa existUserCa = userCaRepository.getUserCaBySlug(slug)
//                .orElseThrow(()->new AppNotFoundException("گواهی کاربر با این شناسه یافت نشد"));
//        return existUserCa;
//    }
//
//
//    @Override
//    public List<UserCa> myCas(String sub) {
//       List<UserCa> myCas = userCaRepository.getUserCaByUser_Sub(sub);
//       return myCas;
//    }
//
//
//
//
//    @Transactional
//    @Override
//    public UserCa createUserCa(UserCaRequestDto req) {
//
//        User user = userService.getUserBySlug(req.getUserSlug());
//
//        CompanyCa companyCa = companyCaRepository
//                .findBySlugForUpdate(req.getCompanyCaSlug())
//                .orElseThrow(() -> new AppNotFoundException(
//                        "گواهی شرکت یافت نشد"
//                ));
//
//
//
//        if (companyCa.getSignaturesCount() == null ||
//                companyCa.getSignaturesCount() < req.getSignatureCount()) {
//            throw new AppBadRequestException(
//                    "تعداد امضاهای درخواستی بیشتر از ظرفیت باقی‌مانده شرکت است"
//            );
//        }
//
//        if (!companyCa.isActive() || !companyCa.isValid()){
//            throw new AppForbiddenException(
//                    "فعالیت معلق یا بدون اجازه میباشد"
//            );
//        }
//
//        UserCa userCa = UserCa.builder()
//                .companyCa(companyCa)
//                .user(user)
//                .amount(BigDecimal.ZERO)
//                .isActive(false)
//                .isValid(false)
//                .caId("")
//                .validityDays(req.getValidityDays())
//                .signatureCount(req.getSignatureCount())
//                .totalSignatureCount(req.getSignatureCount())
//                .status("pending")
//                .privateKeyPassword(
//                        passwordEncoder.encode(req.getPrivateKeyPassword())
//                )
//                .build();
//
//
//
//        return userCaRepository.save(userCa);
//    }
//
//
//
//
//
//
//
//
//    public UserCa findUserCaBySlug(String slug){
//       return userCaRepository.findUserCaBySlug(slug)
//                .orElseThrow(()->new AppNotFoundException("شناسه امضای کاربر یافت نشد."));
//    }
//
//
//    // fixing call back url
//    @Transactional
//    public UserCa callBackUserCa(String userSlug,String userCaSlug , String accessToken){
//        UserCa userca = findUserCaBySlug(userCaSlug);
//        Map<String,Object> user = userService.getUserBySlugForCa(userSlug,accessToken);
//
//        CreatePersonCertificateRequestDto req = CreatePersonCertificateRequestDto.builder()
//                .companyId(userca.getCompanyCa().getCaId())
//                .username(user.get("firstName").toString()+user.get("lastName").toString()+"at" + userca.getCompanyCa().getCompany().getWebsite())
//                .userId(userca.getUser().getSub())
//                .department("")
//                .country(userca.getCompanyCa().getCountry())
//                .state("iran")
//                .location("iran")
//                .email(user.get("email").toString())
//                .validityDays(userca.getValidityDays())
//                .privateKeyPassword(userca.getPrivateKeyPassword())
//                .caPrivateKeyPassword(userca.getCompanyCa().getPrivateKeyPassword())
//                .build();
//
//
//
//        Map<String , Object> res = certificateProducer.createPersonCertificate(req);
//
//
//        System.out.println(res);
//
//        userca.setActive(true);
//        userca.setValid(true);
//        userca.setCaId("");
//        userca.setStatus("paid");
//        userca.setExpiredAt(LocalDateTime.now().plusDays(userca.getValidityDays()));
//
//
//        CompanyCa companyCa = userca.getCompanyCa();
//        companyCa.setSignaturesCount(
//                companyCa.getSignaturesCount() - userca.getTotalSignatureCount()
//        );
//        return userca;
//    }
//
//    @Override
//    public byte[] downloadPrivateKeyFile(String slug) {
//
//        UserCa ca = findUserCaBySlug(slug);
//
//
//        log.info("Sending private key download request");
//
//        Map<String, String> request = new HashMap<>();
//        request.put("companyId", slug);
//        request.put("password", ca.getPrivateKeyPassword());
//        request.put("userId", ca.getCaId());
//
//        Map<String, Object> result =
//                certificateProducer.downloadUserPrivateKey(request);
//
//        System.out.println(result);
//        String base64 = (String) result.get("encryptedPrivateKeyBase64");
//        if (base64 == null || base64.isBlank()) {
//            throw new AppBadRequestException("کلید خصوصی در پاسخ موجود نیست");
//        }
//
//        byte[] keyBytes = Base64.getDecoder().decode(base64);
//
//
//       return keyBytes;
//    }
//
//
//
//
//    @Override
//    public UserCa updateUserCaBySlug(String slug) {
//        return null;
//    }
//}
