package com.app.server.util.signature_service_producer.dto.companyCa.response.report;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyCaInfoDto {

    private String serialNumber;
    private String subject;
    private String notBefore;
    private String notAfter;

    private boolean expired;
    private long remainingDays;
    private boolean expiringSoon;
    /** VALID | EXPIRED | NOT_YET_VALID | REVOKED | SUSPENDED */
    private String validityStatus;

    private boolean revoked;
    private String scope;
    private String revokedAt;
    private String revocationReason;
    private boolean canIssueCertificates;
}