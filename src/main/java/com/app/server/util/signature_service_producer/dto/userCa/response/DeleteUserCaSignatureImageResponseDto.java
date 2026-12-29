package com.app.server.util.signature_service_producer.dto.userCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of deleting a signature image. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeleteUserCaSignatureImageResponseDto {

    private String companyId;
    private String userId;
    private boolean deleted;
}
