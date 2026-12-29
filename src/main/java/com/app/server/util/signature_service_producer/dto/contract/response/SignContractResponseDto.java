package com.app.server.util.signature_service_producer.dto.contract.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Set;

/**
 * Metadata about a freshly-signed PDF contract, returned to the caller
 * right after signing. Carries both the signed and unsigned PDF (as base64
 * and/or raw bytes) so the client can download them directly from this response.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignContractResponseDto {

    private String contractId;
    private String compositeSignerId;
    private List<String> mergedAllowed;
    private Set<String> involvedCompanyIds;
    private List<String> otherCompaniesSorted;
    private String fileName;
    private String companyId;
    private String userId;
    private String signersName;
    private LocalDateTime signedAt;
    private int sizeBytes;

    @ToString.Exclude
    private String unsignedContractBase64;

    @ToString.Exclude
    private String signedContractBase64;

    @JsonIgnore
    @ToString.Exclude
    private byte[] unsignedContractBytes;

    @JsonIgnore
    @ToString.Exclude
    private byte[] signedContractBytes;

    /** بایت‌ها از صف رد نمی‌شوند (برای کوچک ماندن پیام)، پس از base64 ساخته می‌شوند. */
    public byte[] getSignedContractBytes() {
        if (signedContractBytes == null && signedContractBase64 != null) {
            signedContractBytes = Base64.getDecoder().decode(signedContractBase64);
        }
        return signedContractBytes;
    }

    public byte[] getUnsignedContractBytes() {
        if (unsignedContractBytes == null && unsignedContractBase64 != null) {
            unsignedContractBytes = Base64.getDecoder().decode(unsignedContractBase64);
        }
        return unsignedContractBytes;
    }

    // Downloads the signed PDF from the raw bytes field.
    public ResponseEntity<byte[]> downloadSignedContractByBytes() {
        return buildPdfResponse(requireBytes(getSignedContractBytes()), contractId + "-signed.pdf");
    }

    // Downloads the unsigned PDF from the raw bytes field.
    public ResponseEntity<byte[]> downloadUnsignedContractByBytes() {
        return buildPdfResponse(requireBytes(getUnsignedContractBytes()), contractId + "-unsigned.pdf");
    }

    // Downloads the signed PDF by decoding the base64 field.
    public ResponseEntity<byte[]> downloadSignedContractByBase64() {
        return buildPdfResponse(decodeBase64(signedContractBase64), contractId + "-signed.pdf");
    }

    // Downloads the unsigned PDF by decoding the base64 field.
    public ResponseEntity<byte[]> downloadUnsignedContractByBase64() {
        return buildPdfResponse(decodeBase64(unsignedContractBase64), contractId + "-unsigned.pdf");
    }

    // Decodes a base64 string into raw bytes, failing clearly when it is missing.
    private static byte[] decodeBase64(String base64) {
        if (base64 == null || base64.isBlank()) {
            throw new IllegalStateException("محتوای base64 فایل موجود نیست");
        }
        return Base64.getDecoder().decode(base64);
    }

    // Ensures the bytes are present before building a response.
    private static byte[] requireBytes(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            throw new IllegalStateException("محتوای بایتی فایل موجود نیست");
        }
        return bytes;
    }

    // Builds a PDF attachment response for the given bytes and file name.
    private static ResponseEntity<byte[]> buildPdfResponse(byte[] pdf, String fileName) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment().filename(fileName).build().toString())
                .contentLength(pdf.length)
                .body(pdf);
    }
}