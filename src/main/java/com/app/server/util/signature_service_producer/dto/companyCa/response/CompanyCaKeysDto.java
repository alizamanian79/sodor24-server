package com.app.server.util.signature_service_producer.dto.companyCa.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
@lombok.NoArgsConstructor
@lombok.AllArgsConstructor
public class CompanyCaKeysDto {

    private String certificateBase64;

    private String publicKeyBase64;

    private String encryptedPrivateKeyBase64;
}