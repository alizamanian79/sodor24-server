package com.app.server.util.signature_service_producer.dto.userCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.Base64;

/** Encrypted user private key. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DownloadUserCaPrivateKeyResponseDto {

    private String companyId;
    private String userId;
    private String encryptedPrivateKeyBase64;


    public ResponseEntity<byte[]> downloadUserCaPrivateKeyFile(){
        byte[] keyBytes = Base64.getDecoder().decode(encryptedPrivateKeyBase64);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"private-key-" + this.userId + "-" + this.companyId + ".key\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(keyBytes.length)
                .body(keyBytes);
    }

}
