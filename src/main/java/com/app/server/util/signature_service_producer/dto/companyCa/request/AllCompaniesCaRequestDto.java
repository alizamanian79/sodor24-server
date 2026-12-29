package com.app.server.util.signature_service_producer.dto.companyCa.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AllCompaniesCaRequestDto {
    @Builder.Default
    boolean includeUsers=true;
}
