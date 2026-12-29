package com.app.server.util.signature_service_producer.dto.companyCa.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DownloadCompanyCaCertificateRequestDto {

    @NotBlank(message = "شناسه شرکت نمیتواند خالی باشد")
    private String companyId;

    @NotBlank(message = "رمز کیلید خصوصی شرکت نمیتواند خالی باشد")
    private String companyPrivateKeyPassword;
}