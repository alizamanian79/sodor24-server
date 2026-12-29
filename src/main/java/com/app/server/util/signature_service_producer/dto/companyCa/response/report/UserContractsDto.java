package com.app.server.util.signature_service_producer.dto.companyCa.response.report;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserContractsDto {

    private int signedCount;
    private int pendingCount;
    private int totalCount;

    private List<Object> signed;
    private List<Object> pending;
    private List<Object> all;

    /** Set only when reading the contracts failed. */
    private String error;
}