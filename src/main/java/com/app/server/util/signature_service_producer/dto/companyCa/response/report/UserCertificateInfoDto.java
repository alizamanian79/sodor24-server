package com.app.server.util.signature_service_producer.dto.companyCa.response.report;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCertificateInfoDto {

    private boolean exists;

    private String serialNumber;
    private String subject;
    private String notBefore;
    private String notAfter;

    private boolean expired;
    private long remainingDays;
    private boolean expiringSoon;
    /** VALID | EXPIRED | NOT_YET_VALID | REVOKED */
    private String validityStatus;

    private boolean revoked;
    private String mode;
    private boolean reversible;
    private String revokedAt;
    private String revocationReason;

    /** Result of the full chain check (CA signature, revocation, usage). */
    private boolean chainValid;
    /** Reason when chainValid is false, e.g. certificate-expired. */
    private String invalidReason;

    /** Set only when reading the certificate failed. */
    private String error;
}