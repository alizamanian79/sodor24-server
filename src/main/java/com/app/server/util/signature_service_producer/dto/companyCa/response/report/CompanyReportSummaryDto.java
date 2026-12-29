package com.app.server.util.signature_service_producer.dto.companyCa.response.report;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyReportSummaryDto {

    private int totalUsers;
    private int usersWithCertificate;
    private int usersWithValidCertificate;
    private int usersWithExpiredCertificate;
    private int usersWithRevokedCertificate;
    private int usersWithExpiringSoonCertificate;

    private int totalContracts;
    private int signedContracts;
    private int pendingContracts;
}