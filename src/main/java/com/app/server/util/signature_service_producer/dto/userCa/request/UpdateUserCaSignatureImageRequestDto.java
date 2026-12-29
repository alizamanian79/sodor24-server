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

/** Request to replace a user signature image. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserCaSignatureImageRequestDto {

    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه شرکت نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String companyId;

    @NotBlank(message = "شناسه کاربر نمی‌تواند خالی باشد")
    @Size(max = 100, message = "شناسه کاربر نمی‌تواند بیشتر از ۱۰۰ کاراکتر باشد")
    private String userId;

    @NotNull(message = "عکس امضا نمیتواند خالی باشد")
    private MultipartFile image;

    private byte[] imageBytes;

    /** Returns the image bytes from the multipart upload or the raw bytes field. */
    public byte[] readImageBytes() throws IOException {

        if (imageBytes != null) {
            return imageBytes;
        }

        if (image != null && !image.isEmpty()) {
            return image.getBytes();
        }

        return null;
    }
}
