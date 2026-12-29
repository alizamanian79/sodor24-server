package com.app.server.util.signature_service_producer.dto.companyCa.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnRevokeCompanyCaResponseDto {

    private String companyId;
    private boolean revoked;
    private String previousScope;
    private String previousRevokedAt;
    private String previousReason;
    private String reason;
    private String restoredAt;
    private String notAfter;
}