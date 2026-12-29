package com.app.server.util.signature_service_producer.dto.contract.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractSignerInfoDto {
    private String compositeSignerId;
    private String companyId;
    private String userId;
    private String commonName;      // CN from the certificate (null if not signed yet)
    private boolean signed;
    private Integer order;          // 1-based signing order (null if not signed yet)
    private LocalDateTime signedAt; // null if not signed yet
    private String reason;
    private String location;
}