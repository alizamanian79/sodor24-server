package com.app.server.util.signature_service_producer.dto.userCa.response;



import com.app.server.util.signature_service_producer.dto.companyCa.response.report.CompanyCaInfoDto;
import com.app.server.util.signature_service_producer.dto.companyCa.response.report.UserFullReportDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Full report of one user: company CA, certificate, keys and contracts. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetUserCaReportResponseDto {

    private String companyId;
    private String userId;
    private String checkedAt;
    private boolean companyExists;
    private boolean userExists;
    private boolean canSign;
    private CompanyCaInfoDto ca;
    private UserFullReportDto user;
}
