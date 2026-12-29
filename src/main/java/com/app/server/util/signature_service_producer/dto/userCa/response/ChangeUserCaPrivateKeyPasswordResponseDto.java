package com.app.server.util.signature_service_producer.dto.userCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of changing the private key password. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangeUserCaPrivateKeyPasswordResponseDto {

    private String companyId;
    private String userId;
    private boolean passwordChanged;
    private String changedAt;
    private String encryptedPrivateKeyBase64;
}
