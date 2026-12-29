package com.app.server.util.signature_service_producer.dto.companyCa.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetCompanyCaByPrivateKeyRequestDto {

    @NotBlank(message = "شناسه شرکت الزامی است")
    private String companyId;

    @NotNull(message = "فایل کلید خصوصی الزامی است")
    private MultipartFile privateKeyFile;

    @NotBlank(message = "رمز عبور کلید خصوصی الزامی است")
    private String privateKeyPassword;



    public byte[] getPrivateKeyFileBytes() throws IOException {
        if (privateKeyFile != null && !privateKeyFile.isEmpty()) {
            return privateKeyFile.getBytes();
        }

        throw new IllegalArgumentException("private key file is required");
    }
}