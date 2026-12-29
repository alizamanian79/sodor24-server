package com.app.server.util.signature_service_producer.dto.contract.response;


import com.app.server.util.signature_service_producer.dto.contract.request.DownloadContractRequestDto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DownloadContractResponseDto {


    private DownloadContractRequestDto contact;

    @JsonIgnore
    private byte[] bytes;

    public ResponseEntity<byte[]> download() {

        String fileName = contact.getContractId()
                + (contact.isSignedContract() ? "-signed" : "-unsigned") + ".pdf";

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment().filename(fileName).build().toString())
                .contentLength(bytes.length)
                .body(bytes);
    }

}
