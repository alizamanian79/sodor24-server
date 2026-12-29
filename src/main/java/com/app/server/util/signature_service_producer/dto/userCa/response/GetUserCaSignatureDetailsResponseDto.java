package com.app.server.util.signature_service_producer.dto.userCa.response;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Full certificate details, validity and company approval of a user. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetUserCaSignatureDetailsResponseDto {

    private String companyId;
    private String userId;
    private String checkedAt;
    private boolean keyFileMatches;
    private boolean privateKeyMatchesCertificate;
    private boolean valid;
    private String invalidReason;
    private boolean approvedByCompany;
    private boolean canSign;
    private CertificateInfo certificate;
    private Validity validity;
    private Revocation revocation;
    private Approval approval;
    private Object contracts;
    private boolean hasSignatureImage;
    private String signatureImageFormat;

    /** Static certificate facts. */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CertificateInfo {

        private String serialNumber;
        private String subject;
        private String issuer;
        private String signatureAlgorithm;
        private String publicKeyAlgorithm;
        private Integer publicKeyBits;
        private String sha256Fingerprint;
        private boolean digitalSignatureUsage;
    }

    /** Validity period and remaining days. */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Validity {

        private Date notBefore;
        private Date notAfter;
        private boolean expired;
        private boolean notYetValid;
        private long remainingDays;
        private long totalValidityDays;
    }

    /** Revocation state of the user certificate. */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Revocation {

        private boolean revoked;
        private String mode;
        private boolean reversible;
        private String revokedAt;
        private String reason;
    }

    /** Company CA approval state. */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Approval {

        private boolean issuedByCompanyCa;
        private boolean companyCaRevoked;
        private boolean companyCaIssuanceSuspended;
        private boolean approvedByCompany;
    }
}
