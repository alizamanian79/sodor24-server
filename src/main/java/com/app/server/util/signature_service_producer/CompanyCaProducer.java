package com.app.server.util.signature_service_producer;


import com.app.server.util.signature_service_producer.dto.companyCa.request.*;
import com.app.server.util.signature_service_producer.dto.companyCa.response.*;
import com.app.server.util.signature_service_producer.dto.companyCa.response.AllCompaniesCa.AllCompaniesCaResponseDto;
import com.app.server.util.signature_service_producer.dto.companyCa.response.report.CompanyCaFullReportResponseDto;
import com.app.server.util.signature_service_producer.rpc.QueueNames;
import com.app.server.util.signature_service_producer.rpc.RabbitRpcClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CompanyCaProducer {

    private final RabbitRpcClient client;

    public CreateCompanyCaResponseDto createCompanyCa(CreateCompanyCaRequestDto request) {
        return client.call(QueueNames.createCompanyCa, request, CreateCompanyCaResponseDto.class);
    }

    public CompanyCaFullReportResponseDto getCompanyCaFullReport(CompanyCaFullReportRequestDto request) {
        return client.call(QueueNames.getCompanyCaFullReport, request, CompanyCaFullReportResponseDto.class);
    }

    public ChargeCompanyCaResponseDto chargeCompanyCa(ChargeCompanyCaRequestDto request) {
        return client.call(QueueNames.chargeCompanyCa, request, ChargeCompanyCaResponseDto.class);
    }

    public RevokeCompanyCaResponseDto revokeCompanyCa(RevokeCompanyCaRequestDto request) {
        return client.call(QueueNames.revokeCompanyCa, request, RevokeCompanyCaResponseDto.class);
    }

    public UnRevokeCompanyCaResponseDto unrevokeCompanyCa(UnRevokeCompanyCaRequestDto request) {
        return client.call(QueueNames.unrevokeCompanyCa, request, UnRevokeCompanyCaResponseDto.class);
    }

    public AllCompaniesCaResponseDto getAllCompaniesCa(AllCompaniesCaRequestDto request) {
        return client.call(QueueNames.getAllCompaniesCa, request, AllCompaniesCaResponseDto.class);
    }

    public GetCompanyCaResponseDto getCompanyCa(GetCompanyCaRequestDto request) {
        return client.call(QueueNames.getCompanyCa, request, GetCompanyCaResponseDto.class);
    }

    public GetCompanyCaResponseDto getCompanyCaByPrivateKey(GetCompanyCaByPrivateKeyRequestDto request) {
        return client.call(QueueNames.getCompanyCaByPrivateKey, request, GetCompanyCaResponseDto.class);
    }

    public DownloadCompanyCaResponseDto downloadCompanyCaPrivateKey(DownloadCompanyCaPrivateKeyRequestDto request) {
        return client.call(QueueNames.downloadCompanyCaPrivateKey, request, DownloadCompanyCaResponseDto.class);
    }

    public DownloadCompanyCaResponseDto downloadCompanyCaCertificate(DownloadCompanyCaCertificateRequestDto request) {
        return client.call(QueueNames.downloadCompanyCaCertificate, request, DownloadCompanyCaResponseDto.class);
    }

    public ChangeCompanyCaPasswordResponseDto changeCompanyCaPassword(ChangeCompanyCaPasswordRequestDto request) {
        return client.call(QueueNames.changeCompanyCaPassword, request, ChangeCompanyCaPasswordResponseDto.class);
    }
}