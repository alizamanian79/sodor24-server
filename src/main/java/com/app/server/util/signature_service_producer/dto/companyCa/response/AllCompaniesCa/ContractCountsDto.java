package com.app.server.util.signature_service_producer.dto.companyCa.response.AllCompaniesCa;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractCountsDto {

    private int signed;
    private int pending;
    private int total;
}
