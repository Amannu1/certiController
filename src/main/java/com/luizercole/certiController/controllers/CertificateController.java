package com.luizercole.certiController.controllers;

import com.luizercole.certiController.dto.CertificateDTO;
import com.luizercole.certiController.services.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/certificates")
public class CertificateController {

    @Autowired
    private CertificateService certificateService;

    @GetMapping
    public ResponseEntity<List<CertificateDTO>> findAll(){
        List<CertificateDTO> list = certificateService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificateDTO> findById(@PathVariable Long id){
        CertificateDTO dto = certificateService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @PostMapping(
            value = "/import",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<CertificateDTO> importCertificate(
            @RequestParam("file") MultipartFile file,
            @RequestParam("companyId") Long companyId) throws Exception {

        CertificateDTO dto = certificateService.importCertificate(file, companyId);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(dto.getId())
                .toUri();

        return ResponseEntity.created(uri).body(dto);
    }
}
