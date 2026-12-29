package com.app.server.util.signature_service_producer.dto.companyCa.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChangeCompanyCaPasswordRequestDto {

    @NotBlank(message = "شناسه شرکت نمیتواند خالی باشد")
    private String companyId;

    @NotBlank(message = "رمز قبلی خود را وارد نمایید")
    private String oldPassword;

    @NotBlank(message = "رمز جدید خود را وارد نمایید")
    private String newPassword;
}