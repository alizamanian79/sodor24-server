package com.app.server.service;

import com.app.server.dto.request.UserCaRequestDto;
import com.app.server.model.UserCa;
import com.app.server.util.signature_service_producer.dto.userCa.request.DownloadUserCaPrivateKeyRequestDto;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface UserCaService {

    List<UserCa> list();

    UserCa getUserCaBySlug(String slug);

    UserCa createUserCa(UserCaRequestDto req);

    UserCa updateUserCaBySlug(String slug);

    List<UserCa> myCas(String sub);

    UserCa callBackUserCa(String userSlug, String userCaSlug, String accessToken);

    ResponseEntity<byte[]> downloadUserCaPrivateKeyFile(DownloadUserCaPrivateKeyRequestDto req);
}