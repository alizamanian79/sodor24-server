package com.app.server.util.signature_service_producer.dto.contract.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractReportRequestDto {

    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    private String companyId;

    @NotBlank(message = "شناسه قرارداد نمی‌تواند خالی باشد")
    private String contractId;

    @NotNull(message = "فایل PDF الزامی است.")
    private MultipartFile pdfFile;


    public byte[] getPdfBytes() throws IOException {
        return pdfFile.getBytes();
    }

}