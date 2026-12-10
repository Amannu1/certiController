package com.luizercole.certiController.dto;

import com.luizercole.certiController.entities.Certificate;

import java.time.Instant;
import java.time.LocalDateTime;

public class CertificateDTO {

    private Long id;

    private String name;
    private String subject;
    private String issuer;
    private String serialNumber;
    private String fingerprint;

    private LocalDateTime validFrom;
    private LocalDateTime validUntil;

    private Long companyId;

    private Instant createdAt;
    private Instant updatedAt;

    public CertificateDTO() {
    }

    public CertificateDTO(Long id, String name, String subject, String issuer,
                          String serialNumber, String fingerprint,
                          LocalDateTime validFrom, LocalDateTime validUntil,
                          Long companyId, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.name = name;
        this.subject = subject;
        this.issuer = issuer;
        this.serialNumber = serialNumber;
        this.fingerprint = fingerprint;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.companyId = companyId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public CertificateDTO(Certificate certificate) {
        id = certificate.getId();
        name = certificate.getName();
        subject = certificate.getSubject();
        issuer = certificate.getIssuer();
        serialNumber = certificate.getSerialNumber();
        fingerprint = certificate.getFingerprint();
        validFrom = certificate.getValidFrom();
        validUntil = certificate.getValidUntil();
        companyId = certificate.getCompany().getId();
        createdAt = certificate.getCreatedAt();
        updatedAt = certificate.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
    }

    public LocalDateTime getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDateTime validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDateTime getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(LocalDateTime validUntil) {
        this.validUntil = validUntil;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}