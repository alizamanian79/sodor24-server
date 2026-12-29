package com.app.server.util.signature_service_producer.dto.companyCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetCompanyCaResponseDto {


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
    private List<Map<String, Object>> users;
    private Integer userCount;
    private Boolean authenticated;
}