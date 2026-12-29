package com.app.server.util.signature_service_producer.dto.userCa.request;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;

/** Request to renew a user certificate with the same key pair. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChargeUserCaRequestDto {

    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمی‌تواند خالی باشد")
    private String userId;

    @NotBlank(message = "رمز گواهی کاربر نمی‌تواند خالی باشد")
    private String privateKeyPassword;

    @NotBlank(message = "رمز شرکت صادرکننده گواهی نمی‌تواند خالی باشد")
    private String companyCaPrivateKeyPassword;

    @Min(value = 1, message = "مدت اعتبار باید حداقل ۱ روز باشد")
    private int validityDays;

    private String reason;
}
