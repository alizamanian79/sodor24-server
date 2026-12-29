package com.app.server.util.signature_service_producer.dto.userCa.response;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of issuing a user certificate. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserCaResponseDto {

    private String companyId;
    private String userId;
    private boolean reusedExistingKeys;
    private boolean cappedByCaExpiration;
    private String serialNumber;
    private Date notBefore;
    private Date notAfter;
    private Keys keys;
    private SavedFiles savedFiles;

    /** Base64 certificate and keys of the issued user. */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Keys {

        private String certificateBase64;
        private String publicKeyBase64;
        private String encryptedPrivateKeyBase64;
    }

    /** Paths of the files written to storage. */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SavedFiles {

        private String privateKeyPath;
        private String publicKeyPath;
        private String certificatePath;
    }
}
