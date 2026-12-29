package com.app.server.util.signature_service_producer.dto.userCa.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of a user certificate chain verification. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VerifyUserCaResponseDto {

    private String companyId;
    private String userId;
    private String checkedAt;
    private boolean valid;
    private String reason;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String revocationMode;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String revokedAt;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Boolean companyCaIssuanceSuspended;
}
