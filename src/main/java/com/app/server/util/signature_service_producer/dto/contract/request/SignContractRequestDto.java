package com.app.server.util.signature_service_producer.dto.contract.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.SecureRandom;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignContractRequestDto {

    @NotBlank(message = "شناسه شرکت الزامی است")
    private String companyId;

    @NotBlank(message = "شناسه کاربر الزامی است")
    private String userId;

    @NotNull(message = "فایل PDF الزامی است.")
    private MultipartFile pdfFile;

    @NotNull(message = "فایل کیلید الزامی است.")
    private MultipartFile privateKeyFile;

    @ToString.Exclude
    @NotBlank(message = "رمز عبور کلید خصوصی الزامی است")
    private String privateKeyPassword;


    private String allowedSignerIds;



    @Size(max = 200, message = "دلیل امضا نمی‌تواند بیشتر از ۲۰۰ کاراکتر باشد")
    private String reason;

    @Size(max = 200, message = "موقعیت نمی‌تواند بیشتر از ۲۰۰ کاراکتر باشد")
    private String location;


    @NotBlank(message = "شناسه قرارداد نمی‌تواند خالی باشد")
    private String contractId;

    public String getContractId() {
        if (contractId == null || contractId.isBlank()) {
            contractId = "contract-" + new SecureRandom().nextInt(10_000_000, 100_000_000);
        }
        return contractId;
    }






    public byte[] getPdfBytes() throws IOException {
        return this.pdfFile.getBytes();
    }

    public byte[] getPrivateKeyBytes() throws IOException {
        return this.privateKeyFile.getBytes();
    }

}