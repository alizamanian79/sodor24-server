package com.app.server.util.signature_service_producer.dto.companyCa.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class CompanyStatusByKeyRequestDto {

    @NotBlank(message = "شناسه شرکت الزامی است")
    private String companyId;

    @NotBlank(message = "رمز کلید خصوصی الزامی است")
    private String privateKeyPassword;

    @NotNull(message = "فایل کلید خصوصی الزامی است")
    private MultipartFile privateKeyFile;
}