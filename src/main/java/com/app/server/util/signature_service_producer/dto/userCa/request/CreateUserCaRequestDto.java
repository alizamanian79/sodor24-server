package com.app.server.util.signature_service_producer.dto.userCa.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request to issue a user certificate (and key pair when needed). */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserCaRequestDto {


    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه شرکت نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه کاربر نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String userId;

    @NotBlank(message = "نام کاربری نمی‌تواند خالی باشد")
    @Size(max = 100, message = "نام کاربری نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String username;

    @Size(max = 100, message = "نام دپارتمان نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String department;

    @NotBlank(message = "کشور نمی‌تواند خالی باشد")
    @Size(min = 2, max = 2, message = "کد کشور باید دقیقاً ۲ کاراکتر باشد")
    private String country;

    @Size(max = 100, message = "استان نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String state;

    @Size(max = 100, message = "موقعیت مکانی نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String location;

    @NotBlank(message = "ایمیل نمی‌تواند خالی باشد")
    @Email(message = "فرمت ایمیل معتبر نیست")
    @Size(max = 254, message = "ایمیل نمی‌تواند بیشتر از ۲۵۴ کاراکتر باشد")
    private String email;

    @Min(value = 1, message = "مدت اعتبار گواهی باید حداقل ۱ روز باشد")
    @Max(value = 3650, message = "مدت اعتبار گواهی نمی‌تواند بیشتر از ۳۶۵۰ روز باشد")
    private int validityDays;

    @NotBlank(message = "رمز کلید خصوصی کاربر نمی‌تواند خالی باشد")
    private String privateKeyPassword;

    @NotBlank(message = "رمز کلید خصوصی شرکت صادرکننده نمی‌تواند خالی باشد")
    private String companyCaPrivateKeyPassword;
}
