package com.app.server.util.signature_service_producer.dto.companyCa.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RevokeCompanyCaRequestDto {

    @NotBlank(message = "شناسه شرکت نمیتواند خالی باشد")
    private String companyId;

    private String reason;

    private CompanyRevocationScope companyRevocationScope;
}
