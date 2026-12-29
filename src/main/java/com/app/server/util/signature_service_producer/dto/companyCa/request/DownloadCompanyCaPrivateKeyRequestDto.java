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
public class DownloadCompanyCaPrivateKeyRequestDto {
    @NotBlank(message = "شناسه شرکت نمیتواند خالی باشد")
    private String companyId;

    @NotBlank(message = "رمز کیلید خصوصی شرکت نمیتواند خالی باشد")
    private String companyPrivateKeyPasssword;

}
