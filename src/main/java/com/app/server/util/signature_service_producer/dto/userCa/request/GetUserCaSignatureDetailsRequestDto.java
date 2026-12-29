package com.app.server.util.signature_service_producer.dto.userCa.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request for full signature details, proving key-file and password ownership. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetUserCaSignatureDetailsRequestDto {

    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه شرکت نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه کاربر نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String userId;

    @NotBlank(message = "رمز کلید خصوصی کاربر نمی‌تواند خالی باشد")
    private String privateKeyFilePassword;


    @NotNull(message = "فایل کلید خصوصی الزامی است")
    private MultipartFile privateKeyFile;


    private byte[] privateKeyBytes;

    /** Returns the key file bytes from the multipart upload or the raw bytes field; fails when neither is present. */
    public byte[] readPrivateKeyBytes() throws IOException {

        if (privateKeyBytes != null && privateKeyBytes.length > 0) {
            return privateKeyBytes;
        }

        if (privateKeyFile != null && !privateKeyFile.isEmpty()) {
            return privateKeyFile.getBytes();
        }

        throw new IllegalArgumentException("private key file is missing");
    }
}
