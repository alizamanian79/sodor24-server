package com.app.server.util.signature_service_producer.dto.companyCa.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCompanyCaResponseDto {
    private String companyId;

    private String serialNumber;

    private String notBefore;

    private String notAfter;

    private CompanyCaKeysDto keys;
}
