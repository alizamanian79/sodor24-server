package com.app.server.util.signature_service_producer.dto.companyCa.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateCompanyCaRequestDto {
    @NotBlank(message = "شناسه شرکت الزامی است")
    private String companyId;

    @NotBlank(message = "نام شرکت الزامی است")
    private String companyName;

    @NotBlank(message = "کشور الزامی است")
    private String country;

    @NotBlank(message = "شهر یا ایالت الزامی است")
    private String state;

    @NotBlank(message = "ادرس الزامی است")
    private String location;

    @NotNull(message = "مدت اعتبار گواهی الزامی است")
    @Min(value = 1, message = "مدت اعتبار باید حداقل یک روز باشد")
    private Integer validityDays;

    @NotBlank(message = "رمز عبور کلید خصوصی الزامی است")
    private String privateKeyPassword;
}