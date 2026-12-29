package com.app.server.util.signature_service_producer.dto.userCa.response;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of lifting a HOLD revocation. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnrevokeUserCaResponseDto {

    private String companyId;
    private String userId;
    private boolean revoked;
    private String previousMode;
    private String previousRevokedAt;
    private String previousReason;
    private String reason;
    private String restoredAt;
    private Date notAfter;
}
