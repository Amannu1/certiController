package com.luizercole.certiController.services;

import com.luizercole.certiController.dto.CertificateDTO;
import com.luizercole.certiController.entities.Certificate;
import com.luizercole.certiController.entities.Company;
import com.luizercole.certiController.repositories.CertificateRepository;
import com.luizercole.certiController.repositories.CompanyRepository;
import com.luizercole.certiController.services.exceptions.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository certificateRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Transactional(readOnly = true)
    public List<CertificateDTO> findAll(){
        List<Certificate> list = certificateRepository.findAll();
        return list.stream().map(x -> new CertificateDTO(x)).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CertificateDTO findById(Long id){
        Optional<Certificate> obj = certificateRepository.findById(id);
        Certificate entity = obj.orElseThrow(() -> new EntityNotFoundException("Entity not found"));
        return new CertificateDTO(entity);
    }

    @Transactional
    public CertificateDTO importCertificate(MultipartFile file, Long companyId) throws Exception {

        validateCertificate(file);

        Company company = findCompany(companyId);

        X509Certificate x509 = extractCertificate(file);

        Certificate certificate = buildCertificate(file.getOriginalFilename(), x509, company);

        return new CertificateDTO(certificate);
    }

    private void validateCertificate(MultipartFile file){
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Selecione um arquivo .cer.");
        }

        String filename = file.getOriginalFilename();
        if (filename == null || !filename.toLowerCase().endsWith(".cer")) {
            throw new IllegalArgumentException("O arquivo deve ter a extensão .cer.");
        }
    }

    private Company findCompany(Long companyId){
        return companyRepository.findById(companyId).orElseThrow(() -> new EntityNotFoundException("Company not found"));
    }

    private X509Certificate extractCertificate(MultipartFile file) {
        try (InputStream input = file.getInputStream()) {
            CertificateFactory factory = CertificateFactory.getInstance("X.509");

            return (X509Certificate) factory.generateCertificate(input);

        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Não foi possível ler o certificado .cer.", e);
        }
    }

    private Certificate buildCertificate(String filename, X509Certificate x509, Company company) throws Exception {
        Certificate entity = new Certificate();
        entity.setName(filename);
        entity.setSubject(x509.getSubjectX500Principal().getName());
        entity.setIssuer(x509.getIssuerX500Principal().getName());
        entity.setSerialNumber(x509.getSerialNumber().toString(16));
        entity.setFingerprint(toSha256(x509));
        entity.setValidFrom(x509.getNotBefore().toInstant().atZone(ZoneOffset.UTC).toLocalDateTime());
        entity.setValidUntil(x509.getNotAfter().toInstant().atZone(ZoneOffset.UTC).toLocalDateTime());
        entity.setCompany(company);
        certificateRepository.save(entity);

        return entity;
    }

    private String toSha256(X509Certificate certificate) throws Exception {
        byte[] digest = MessageDigest.getInstance("SHA-256")
                .digest(certificate.getEncoded());

        StringBuilder fingerprint = new StringBuilder();
        for (byte value : digest) {
            if (!fingerprint.isEmpty()) {
                fingerprint.append(":");
            }
            fingerprint.append(String.format("%02X", value));
        }
        return fingerprint.toString();
    }
}
