package com.app.server.util.signature_service_producer.dto.userCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of revoking a user certificate. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RevokeUserCaResponseDto {

    private String companyId;
    private String userId;
    private boolean revoked;
    private String mode;
    private boolean reversible;
    private String reason;
    private String revokedAt;
}
