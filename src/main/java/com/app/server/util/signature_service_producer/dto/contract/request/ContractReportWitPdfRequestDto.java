package com.app.server.util.signature_service_producer.dto.contract.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractReportWitPdfRequestDto {

    private MultipartFile pdfFile;



     public byte[] getPdfBytes() throws IOException {
       return this.pdfFile.getBytes();
     };
}