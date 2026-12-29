package com.app.server.util.signature_service_producer.rpc;

import java.util.List;

/** اسم هر صف دقیقاً همان اسم متد سرویس است. */
public final class QueueNames {

    private QueueNames() {
    }

    public static final String EXCHANGE = "signature.rpc";

    public static final String createCompanyCa = "createCompanyCa";
    public static final String getCompanyCaFullReport = "getCompanyCaFullReport";
    public static final String chargeCompanyCa = "chargeCompanyCa";
    public static final String revokeCompanyCa = "revokeCompanyCa";
    public static final String unrevokeCompanyCa = "unrevokeCompanyCa";
    public static final String getAllCompaniesCa = "getAllCompaniesCa";
    public static final String getCompanyCa = "getCompanyCa";
    public static final String getCompanyCaByPrivateKey = "getCompanyCaByPrivateKey";
    public static final String downloadCompanyCaPrivateKey = "downloadCompanyCaPrivateKey";
    public static final String downloadCompanyCaCertificate = "downloadCompanyCaCertificate";
    public static final String changeCompanyCaPassword = "changeCompanyCaPassword";
    public static final String createUserCa = "createUserCa";
    public static final String verifyUserCa = "verifyUserCa";
    public static final String revokeUserCa = "revokeUserCa";
    public static final String unrevokeUserCa = "unrevokeUserCa";
    public static final String getUserCaStatus = "getUserCaStatus";
    public static final String downloadUserCaPrivateKey = "downloadUserCaPrivateKey";
    public static final String downloadUserCaCertificate = "downloadUserCaCertificate";
    public static final String changeUserCaPrivateKeyPassword = "changeUserCaPrivateKeyPassword";
    public static final String saveUserCaSignatureImage = "saveUserCaSignatureImage";
    public static final String updateUserCaSignatureImage = "updateUserCaSignatureImage";
    public static final String downloadUserCaSignatureImage = "downloadUserCaSignatureImage";
    public static final String deleteUserCaSignatureImage = "deleteUserCaSignatureImage";
    public static final String chargeUserCa = "chargeUserCa";
    public static final String getUserCaSignatureDetails = "getUserCaSignatureDetails";
    public static final String getUserCaReport = "getUserCaReport";
    public static final String signContract = "signContract";
    public static final String contractReport = "contractReport";
    public static final String contractReportWitPdf = "contractReportWitPdf";
    public static final String downloadContract = "downloadContract";
    public static final String addContractSigners = "addContractSigners";
    public static final String removeContractSigners = "removeContractSigners";
    public static final String deleteContract = "deleteContract";
    public static final String userContracts = "userContracts";
    public static final String contractSignersList = "contractSignersList";

    public static final List<String> ALL = List.of(
            createCompanyCa,
            getCompanyCaFullReport,
            chargeCompanyCa,
            revokeCompanyCa,
            unrevokeCompanyCa,
            getAllCompaniesCa,
            getCompanyCa,
            getCompanyCaByPrivateKey,
            downloadCompanyCaPrivateKey,
            downloadCompanyCaCertificate,
            changeCompanyCaPassword,
            createUserCa,
            verifyUserCa,
            revokeUserCa,
            unrevokeUserCa,
            getUserCaStatus,
            downloadUserCaPrivateKey,
            downloadUserCaCertificate,
            changeUserCaPrivateKeyPassword,
            saveUserCaSignatureImage,
            updateUserCaSignatureImage,
            downloadUserCaSignatureImage,
            deleteUserCaSignatureImage,
            chargeUserCa,
            getUserCaSignatureDetails,
            getUserCaReport,
            signContract,
            contractReport,
            contractReportWitPdf,
            downloadContract,
            addContractSigners,
            removeContractSigners,
            deleteContract,
            userContracts,
            contractSignersList
    );
}
