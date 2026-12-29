package com.app.server.util.signature_service_producer.dto.userCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of saving a signature image. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaveUserCaSignatureImageResponseDto {

    private String companyId;
    private String userId;
    private String format;
    private int sizeBytes;
    private String createdAt;
}
