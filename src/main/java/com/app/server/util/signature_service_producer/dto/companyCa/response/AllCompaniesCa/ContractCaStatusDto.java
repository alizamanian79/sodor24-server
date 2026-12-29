package com.app.server.util.signature_service_producer.dto.companyCa.response.AllCompaniesCa;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractCaStatusDto {

    private String contractId;
    private String status;
    private boolean userHasSigned;
    private boolean userIsAllowed;
    private boolean fullySigned;
    private int signatureCount;
    private int maxAllowedSignatures;

    private List<String> allowedSignerIds;
    private List<String> signedSignerIds;
    private List<String> remainingSignerIds;

    private boolean hasUnsignedFile;
    private boolean hasSignedFile;
    private long sizeBytes;

    private String lastSignDate;
    private String lastActivityAt;

    private List<String> involvedCompanyIds;
}
