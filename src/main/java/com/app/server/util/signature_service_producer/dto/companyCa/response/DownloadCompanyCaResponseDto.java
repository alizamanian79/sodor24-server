package com.app.server.util.signature_service_producer.dto.companyCa.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.Base64;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DownloadCompanyCaResponseDto {
    private String companyId;
    private String encryptedCertificateBase64;
    private String encryptedPrivateKeyBase64;


    public ResponseEntity<byte[]> downloadCompanyCaPrivateKey(){
        byte[] keyBytes = Base64.getDecoder().decode(this.encryptedPrivateKeyBase64);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"private-key-" + this.companyId + ".key\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(keyBytes.length)
                .body(keyBytes);
    }

    public ResponseEntity<byte[]> downloadCompanyCaCertificate(){
        byte[] keyBytes = Base64.getDecoder().decode(this.encryptedCertificateBase64);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"certificate-key-" + this.companyId + ".crt\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(keyBytes.length)
                .body(keyBytes);
    }


}
