package com.app.server.util.signature_service_producer.dto.companyCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RevokeCompanyCaResponseDto {

    private String companyId;
    private boolean revoked;
    private String scope;
    private boolean issuanceBlocked;
    private boolean existingCertificatesInvalidated;
    private String previousScope;
    private String reason;
    private String revokedAt;
}