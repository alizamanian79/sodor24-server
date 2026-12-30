package com.app.server.controller;

import com.app.server.dto.request.UserCaRequestDto;
import com.app.server.dto.response.CustomResponseDto;
import com.app.server.model.UserCa;
import com.app.server.service.UserCaService;
import com.app.server.service.UserService;
import com.app.server.util.signature_service_producer.dto.userCa.request.DownloadUserCaPrivateKeyRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/ca/users")
@Slf4j
public class UserCaController {

    private final UserCaService userCaService;
    private final UserService userService;
    private final RedisTemplate<Object, Object> redisTemplate;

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


    @PostMapping("/download/private-key")
    ResponseEntity<byte[]> downloadUserCaPrivateKeyFile(@RequestBody DownloadUserCaPrivateKeyRequestDto req){

        return userCaService.downloadUserCaPrivateKeyFile(req);
    }


}
