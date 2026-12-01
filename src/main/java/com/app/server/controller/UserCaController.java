package com.app.server.controller;

import com.app.server.dto.request.UserCaRequestDto;
import com.app.server.dto.response.CustomResponseDto;
import com.app.server.exception.AppBadRequestException;
import com.app.server.model.UserCa;
import com.app.server.service.UserCaService;
import com.app.server.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/ca/users")
@Slf4j
public class UserCaController {

    private final UserCaService userCaService;
    private final UserService userService;

    @GetMapping
    public List<UserCa> list(){
        return userCaService.list();
    }

    @GetMapping("/find/{userSub}")
    public UserCa getBySlug(@PathVariable String userSub){
        return userCaService.getUserCaBySlug(userSub);
    }

    @GetMapping("/me")
    public List<UserCa> myCas(@AuthenticationPrincipal Jwt auth){
        return userCaService.myCas(auth.getSubject().toString());
    }

    @GetMapping("/find-user-by-slug/{slug}")
    public CustomResponseDto findUserNamewithSlug(
            @PathVariable String slug,
            @RequestHeader("Authorization") String accessToken) {

        return CustomResponseDto.builder()
                .data(userService.getUserBySlugForCa(slug, accessToken))
                .message("کاربر با موفقیت پیدا شد")
                .status(200)
                .build();
    }

    @PostMapping
    public UserCa create(@RequestBody UserCaRequestDto req){
        return userCaService.createUserCa(req);
    }



    @GetMapping("/{userSlug}/callback/{caSlug}")
    public UserCa callback(@PathVariable String userSlug,
                           @PathVariable String caSlug,
                           @RequestHeader("Authorization") String accessToken){
        return userCaService.callBackUserCa(userSlug,caSlug,accessToken);
    }


    @PostMapping("/download/private-key/{caSlug}")
    ResponseEntity<byte[]> downloadUserPrivateKey(@PathVariable String caSlug){
        Map<String , Object> result = userCaService.downloadPrivateKeyFile(caSlug);
        log.info("Private key response: {}", result);

        if (result == null || result.isEmpty()) {
            throw new AppBadRequestException("پاسخی از سرویس گواهی دریافت نشد");
        }

        if (Boolean.FALSE.equals(result.get("success"))) {
            String message = String.valueOf(result.getOrDefault("msg", "خطا در دریافت کلید خصوصی"));

            return ResponseEntity.badRequest()
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(message.getBytes(StandardCharsets.UTF_8));
        }

        String base64 = (String) result.get("encryptedPrivateKeyBase64");

        if (base64 == null || base64.isBlank()) {
            throw new AppBadRequestException("کلید خصوصی در پاسخ موجود نیست");
        }

        byte[] keyBytes = Base64.getDecoder().decode(base64);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"private_key.key\""
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(keyBytes.length)
                .body(keyBytes);
    }


}
