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

/** User certificate with its revocation state. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DownloadUserCaCertificateResponseDto {

    private String companyId;
    private String userId;
    private boolean revoked;
    private String revocationMode;
    private String certificateBase64;


    public ResponseEntity<byte[]> downloadUserCaCertificateFile(){
        byte[] certificateBytes = Base64.getDecoder().decode(certificateBase64);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"certificate-" + this.userId + "-" + this.companyId + ".crt\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(certificateBytes.length)
                .body(certificateBytes);
    }

}
