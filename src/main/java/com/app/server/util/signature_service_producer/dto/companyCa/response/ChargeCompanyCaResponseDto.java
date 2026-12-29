package com.app.server.util.signature_service_producer.dto.companyCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChargeCompanyCaResponseDto {

    private String companyId;
    private boolean renewed;
    private boolean keyReused;

    private String serialNumber;
    private String notBefore;
    private String notAfter;

    private String previousSerialNumber;
    private String previousNotAfter;

    private String archivedCertificatePath;

    private CompanyCaKeysDto keys;
}