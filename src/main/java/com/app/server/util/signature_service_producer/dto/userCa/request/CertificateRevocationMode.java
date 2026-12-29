package com.app.server.util.signature_service_producer.dto.userCa.request;

/** How a user certificate is revoked: reversible suspension or permanent. */
public enum CertificateRevocationMode {

    /** Reversible suspension (RFC 5280 certificateHold). */
    HOLD,

    /** Irreversible; a new certificate must be issued. */
    PERMANENT
}