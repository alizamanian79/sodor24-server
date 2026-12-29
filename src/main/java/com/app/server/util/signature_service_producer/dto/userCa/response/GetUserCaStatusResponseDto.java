package com.app.server.util.signature_service_producer.dto.userCa.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Validity and revocation status of a user certificate. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetUserCaStatusResponseDto {

    private String companyId;
    private String userId;
    private String checkedAt;
    private boolean exists;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String serialNumber;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Date notBefore;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Date notAfter;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Boolean expired;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Boolean revoked;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String mode;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Boolean reversible;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String revokedAt;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String revocationReason;
}
