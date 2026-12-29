package com.app.server.util.signature_service_producer.dto.companyCa.response.report;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyCaFullReportResponseDto {

    private String companyId;
    private String checkedAt;
    private boolean exists;

    private CompanyCaInfoDto ca;
    private CompanyReportSummaryDto summary;
    private List<UserFullReportDto> users;
}