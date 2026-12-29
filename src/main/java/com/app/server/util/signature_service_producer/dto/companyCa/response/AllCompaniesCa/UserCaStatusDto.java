package com.app.server.util.signature_service_producer.dto.companyCa.response.AllCompaniesCa;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCaStatusDto {

    private String userId;
    private boolean certificateExists;
    private String serialNumber;
    private String notBefore;
    private String notAfter;
    private boolean expired;
    private boolean revoked;
    private String mode;
    private boolean reversible;
    private String revokedAt;
    private String revocationReason;
    private boolean hasSignatureImage;

    private UserContractsStatusDto contracts;
}
