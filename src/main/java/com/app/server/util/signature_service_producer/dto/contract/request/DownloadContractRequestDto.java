package com.app.server.util.signature_service_producer.dto.contract.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DownloadContractRequestDto {


    @NotBlank(message = "شناسه قرارداد نمیتواند خالی باشد")
    private String contractId;

    @Builder.Default
    @JsonProperty("isSignedContract")
    private boolean isSignedContract = true;


}
