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
public class DeleteContractResponseDto {

    private boolean success;

    private String companyId;

    private String contractId;

    private Set<String> alsoDeletedFromCompanies;

    private String message;
}