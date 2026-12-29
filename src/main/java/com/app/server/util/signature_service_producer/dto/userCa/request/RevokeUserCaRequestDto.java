package com.app.server.util.signature_service_producer.dto.userCa.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request to revoke (HOLD or PERMANENT) a user certificate. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RevokeUserCaRequestDto {


    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه شرکت نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه کاربر نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String userId;

    private CertificateRevocationMode certificateRevocationMode;

    private String reason;
}