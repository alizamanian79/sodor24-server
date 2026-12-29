package com.app.server.util.signature_service_producer;


import com.app.server.util.signature_service_producer.dto.userCa.request.*;
import com.app.server.util.signature_service_producer.dto.userCa.response.*;
import com.app.server.util.signature_service_producer.rpc.QueueNames;
import com.app.server.util.signature_service_producer.rpc.RabbitRpcClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserCaProducer {

    private final RabbitRpcClient client;

    public CreateUserCaResponseDto createUserCa(CreateUserCaRequestDto request) {
        return client.call(QueueNames.createUserCa, request, CreateUserCaResponseDto.class);
    }

    public VerifyUserCaResponseDto verifyUserCa(VerifyUserCaRequestDto request) {
        return client.call(QueueNames.verifyUserCa, request, VerifyUserCaResponseDto.class);
    }

    public RevokeUserCaResponseDto revokeUserCa(RevokeUserCaRequestDto request) {
        return client.call(QueueNames.revokeUserCa, request, RevokeUserCaResponseDto.class);
    }

    public UnrevokeUserCaResponseDto unrevokeUserCa(UnrevokeUserCaRequestDto request) {
        return client.call(QueueNames.unrevokeUserCa, request, UnrevokeUserCaResponseDto.class);
    }

    public GetUserCaStatusResponseDto getUserCaStatus(GetUserCaStatusRequestDto request) {
        return client.call(QueueNames.getUserCaStatus, request, GetUserCaStatusResponseDto.class);
    }

    public DownloadUserCaPrivateKeyResponseDto downloadUserCaPrivateKey(DownloadUserCaPrivateKeyRequestDto request) {
        return client.call(QueueNames.downloadUserCaPrivateKey, request, DownloadUserCaPrivateKeyResponseDto.class);
    }

    public DownloadUserCaCertificateResponseDto downloadUserCaCertificate(DownloadUserCaCertificateRequestDto request) {
        return client.call(QueueNames.downloadUserCaCertificate, request, DownloadUserCaCertificateResponseDto.class);
    }

    public ChangeUserCaPrivateKeyPasswordResponseDto changeUserCaPrivateKeyPassword(ChangeUserCaPrivateKeyPasswordRequestDto request) {
        return client.call(QueueNames.changeUserCaPrivateKeyPassword, request, ChangeUserCaPrivateKeyPasswordResponseDto.class);
    }

    public SaveUserCaSignatureImageResponseDto saveUserCaSignatureImage(SaveUserCaSignatureImageRequestDto request) {
        return client.call(QueueNames.saveUserCaSignatureImage, request, SaveUserCaSignatureImageResponseDto.class);
    }

    public UpdateUserCaSignatureImageResponseDto updateUserCaSignatureImage(UpdateUserCaSignatureImageRequestDto request) {
        return client.call(QueueNames.updateUserCaSignatureImage, request, UpdateUserCaSignatureImageResponseDto.class);
    }

    public DownloadUserCaSignatureImageResponseDto downloadUserCaSignatureImage(DownloadUserCaSignatureImageRequestDto request) {
        return client.call(QueueNames.downloadUserCaSignatureImage, request, DownloadUserCaSignatureImageResponseDto.class);
    }

    public DeleteUserCaSignatureImageResponseDto deleteUserCaSignatureImage(DeleteUserCaSignatureImageRequestDto request) {
        return client.call(QueueNames.deleteUserCaSignatureImage, request, DeleteUserCaSignatureImageResponseDto.class);
    }

    public ChargeUserCaResponseDto chargeUserCa(ChargeUserCaRequestDto request) {
        return client.call(QueueNames.chargeUserCa, request, ChargeUserCaResponseDto.class);
    }

    public GetUserCaSignatureDetailsResponseDto getUserCaSignatureDetails(GetUserCaSignatureDetailsRequestDto request) {
        return client.call(QueueNames.getUserCaSignatureDetails, request, GetUserCaSignatureDetailsResponseDto.class);
    }

    public GetUserCaReportResponseDto getUserCaReport(GetUserCaReportRequestDto request) {
        return client.call(QueueNames.getUserCaReport, request, GetUserCaReportResponseDto.class);
    }
}
