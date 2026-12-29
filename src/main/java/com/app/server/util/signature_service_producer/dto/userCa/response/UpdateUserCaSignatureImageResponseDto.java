package com.app.server.util.signature_service_producer.dto.userCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of replacing a signature image. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserCaSignatureImageResponseDto {

    private String companyId;
    private String userId;
    private String format;
    private int sizeBytes;
    private String updatedAt;
}
