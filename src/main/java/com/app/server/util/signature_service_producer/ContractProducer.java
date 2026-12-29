package com.app.server.util.signature_service_producer;


import com.app.server.util.signature_service_producer.dto.contract.request.*;
import com.app.server.util.signature_service_producer.dto.contract.response.*;
import com.app.server.util.signature_service_producer.rpc.QueueNames;
import com.app.server.util.signature_service_producer.rpc.RabbitRpcClient;
import org.springframework.stereotype.Component;

@Component
public class ContractProducer {

    private final RabbitRpcClient client;

    public ContractProducer(RabbitRpcClient client) {
        this.client = client;
    }

    public SignContractResponseDto signContract(SignContractRequestDto request) {
        return client.call(QueueNames.signContract, request, SignContractResponseDto.class);
    }

    public ContractReportResponseDto contractReport(ContractReportRequestDto request) {
        return client.call(QueueNames.contractReport, request, ContractReportResponseDto.class);
    }

    public ContractReportResponseDto contractReportWitPdf(ContractReportWitPdfRequestDto request) {
        return client.call(QueueNames.contractReportWitPdf, request, ContractReportResponseDto.class);
    }

    public DownloadContractResponseDto downloadContract(DownloadContractRequestDto request) {
        return client.call(QueueNames.downloadContract, request, DownloadContractResponseDto.class);
    }

    public AddOrRemoveContractSignersResponseDto addContractSigners(AddOrRemoveContractSignersRequestDto request) {
        return client.call(QueueNames.addContractSigners, request, AddOrRemoveContractSignersResponseDto.class);
    }

    public AddOrRemoveContractSignersResponseDto removeContractSigners(AddOrRemoveContractSignersRequestDto request) {
        return client.call(QueueNames.removeContractSigners, request, AddOrRemoveContractSignersResponseDto.class);
    }

    public DeleteContractResponseDto deleteContract(DeleteContractRequestDto request) {
        return client.call(QueueNames.deleteContract, request, DeleteContractResponseDto.class);
    }

    @SuppressWarnings("unchecked")
    public java.util.Map<String, Object> userContracts(UserContractsRequestDto request) {
        return client.call(QueueNames.userContracts, request, java.util.Map.class);
    }

    public ContractReportResponseDto contractSignersList(ContractSignersListRequestDto request) {
        return client.call(QueueNames.contractSignersList, request, ContractReportResponseDto.class);
    }
}
