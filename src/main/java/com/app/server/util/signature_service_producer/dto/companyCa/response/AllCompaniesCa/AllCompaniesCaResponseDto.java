package com.app.server.util.signature_service_producer.dto.companyCa.response.AllCompaniesCa;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllCompaniesCaResponseDto {

    private String checkedAt;
    private int count;
    private List<CompanyCaStatusDto> companies;
}
