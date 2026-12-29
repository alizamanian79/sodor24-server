package com.app.server.util.signature_service_producer.dto.contract.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractSignersListRequestDto {
    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    private String companyId;

    @NotBlank(message = "شناسه قرارداد نمی‌تواند خالی باشد")
    private String contractId;
}
