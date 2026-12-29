package com.app.server.util.signature_service_producer.dto.contract.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractReportResponseDto {
    private String contractId;
    private ContractSignerInfoDto creator;        // first signer = contract creator
    private String metadataAuthor;                // author stored in PDF metadata
    private int maxSignatures;
    private int totalAllowed;
    private int signedCount;
    private int pendingCount;
    private boolean fullySigned;
    private Set<String> involvedCompanyIds;
    private List<ContractSignerInfoDto> signedSigners;   // in signing order
    private List<ContractSignerInfoDto> pendingSigners;  // allowed but not signed yet
    private List<ContractSignerInfoDto> unexpectedSigners; // signed but not in allowed list (should be empty)
}