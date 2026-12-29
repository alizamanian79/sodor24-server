package com.app.server.util.signature_service_producer.dto.companyCa.response.AllCompaniesCa;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserContractsStatusDto {

    private List<ContractCaStatusDto> all;
    private ContractCountsDto counts;
    private List<ContractCaStatusDto> signed;
    private List<ContractCaStatusDto> pending;
}
