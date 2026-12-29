package com.app.server.util.signature_service_producer.dto.companyCa.response.AllCompaniesCa;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyCaStatusDto {

    private String companyId;
    private String checkedAt;
    private boolean exists;
    private String serialNumber;
    private String notBefore;
    private String notAfter;
    private boolean expired;
    private boolean revoked;
    private String scope;
    private String revokedAt;
    private String revocationReason;
    private boolean canIssueCertificates;
    private Integer userCount;
    private List<UserCaStatusDto> users;
}
