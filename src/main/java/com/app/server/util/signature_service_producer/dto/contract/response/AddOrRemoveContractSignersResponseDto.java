package com.app.server.util.signature_service_producer.dto.contract.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddOrRemoveContractSignersResponseDto {
    private String companyId;
    private String contractId;
    private List<String> signerIds;
    private List<String> alreadyPresentSignerIds;
    private List<String> currentAllowedSignerIds;
    private Set<String> syncedCompanyIds;
    private String message;
    private boolean success;
}
