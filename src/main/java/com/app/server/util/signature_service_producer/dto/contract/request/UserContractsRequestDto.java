package com.app.server.util.signature_service_producer.dto.contract.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserContractsRequestDto {
    @NotBlank(message = "شناسه شرکت نمیتواند خالی باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمیتواند خالی باشد")
    private String userId;
}
