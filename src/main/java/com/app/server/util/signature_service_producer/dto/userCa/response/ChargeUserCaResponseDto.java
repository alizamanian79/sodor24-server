package com.app.server.util.signature_service_producer.dto.userCa.response;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of renewing a user certificate. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChargeUserCaResponseDto {

    private String companyId;
    private String userId;
    private boolean renewed;
    private boolean cappedByCaExpiration;
    private long carriedOverDays;
    private String previousSerialNumber;
    private Date previousNotAfter;
    private String serialNumber;
    private Date notBefore;
    private Date notAfter;
    private String renewedAt;
    private String certificateBase64;
}
