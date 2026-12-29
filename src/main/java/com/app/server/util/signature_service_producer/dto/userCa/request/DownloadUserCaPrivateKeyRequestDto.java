package com.app.server.util.signature_service_producer.dto.userCa.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request to download the encrypted user private key. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DownloadUserCaPrivateKeyRequestDto {

    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه شرکت نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه کاربر نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String userId;

    @NotBlank(message = "رمز کلید خصوصی کاربر نمی‌تواند خالی باشد")
    private String privateKeyPassword;
}
