package com.app.server.util.signature_service_producer.dto.companyCa.request;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChargeCompanyCaRequestDto {

    @NotBlank(message = "شناسه شرکت الزامی است")
    private String companyId;

    @NotBlank(message = "رمز ca شرکت الزامی است")
    private String caPrivateKeyPassword;


    @Min(value = 1,message = "روز های تمدید باید حدقل 1 باشد")
    private int validityDays;
}
