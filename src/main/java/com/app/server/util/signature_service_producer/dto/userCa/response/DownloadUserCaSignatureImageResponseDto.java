package com.app.server.util.signature_service_producer.dto.userCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Stored signature image as Base64. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DownloadUserCaSignatureImageResponseDto {

    private String companyId;
    private String userId;
    private String format;
    private String contentType;
    private String imageBase64;
}
