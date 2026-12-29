package com.app.server.util.signature_service_producer.dto.userCa.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangeUserCaPrivateKeyPasswordRequestDto {

    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمی‌تواند خالی باشد")
    private String userId;

    @NotBlank(message = "رمزعبور قدیمی نمی‌تواند خالی باشد")
    private String oldPassword;

    @NotBlank(message = "رمزعبور جدید نمی‌تواند خالی باشد")
    private String newPassword;
}
