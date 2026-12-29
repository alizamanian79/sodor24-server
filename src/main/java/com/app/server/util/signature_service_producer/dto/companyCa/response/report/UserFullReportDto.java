package com.app.server.util.signature_service_producer.dto.companyCa.response.report;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserFullReportDto {

    private String userId;

    private UserCertificateInfoDto certificate;

    private boolean hasPrivateKey;
    private boolean hasPublicKey;
    private boolean hasSignatureImage;

    private UserContractsDto contracts;
}