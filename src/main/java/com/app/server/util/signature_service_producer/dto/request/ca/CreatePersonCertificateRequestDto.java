package com.app.server.util.signature_service_producer.dto.request.ca;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CreatePersonCertificateRequestDto {


    private String companyId;

    private String userId;

    private String username;

    private String department;

    private String country;

    private String state;

    private String location;

    private String email;

    private int validityDays;



    private String privateKeyPassword;
    private String caPrivateKeyPassword;


    }