package vn.com.elearning.controller;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.CertificateCreateDTO;
import vn.com.elearning.dto.CertificateDTO;
import vn.com.elearning.entity.Certificate;
import vn.com.elearning.service.CertificateService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("certificates")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Slf4j
public class CertificateController {
    @Autowired
    CertificateService certificateService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        log.info("Search All Certificate");
        List<Certificate> certificates = certificateService.getAll();
        List<CertificateDTO> certificateDTOS = new ArrayList<>();

        if (certificates.isEmpty()) {
            log.warn("Certificate list is empty");
            return new ResponseEntity<>(certificateDTOS, HttpStatus.OK);
        }

        certificates.forEach(certificate -> {
            CertificateDTO certificateDTO = new CertificateDTO();
            certificateDTO.setId(certificate.getId());
            certificateDTO.setCertificateName(certificate.getCertificateName());
            certificateDTOS.add(certificateDTO);
        });
        log.info("Return All Certificates");
        return new ResponseEntity<>(certificateDTOS, HttpStatus.OK);
    }

    @GetMapping("search")
    public ResponseEntity<?> getByNameCertificate(@RequestParam(required = false, defaultValue = "") String certificateName) {
        log.info("Search Certificate By Name" );
        List<Certificate> certificates = certificateService.getByName(certificateName);
        List<CertificateDTO> certificateDTOS = new ArrayList<>();
        if (certificates.isEmpty()) {
            log.info("No certificate found with certificate name containing: '{}'", certificateName);
            return new ResponseEntity<>(certificateDTOS, HttpStatus.OK);
        }

        certificates.forEach(certificate -> {
            CertificateDTO certificateDTO = new CertificateDTO();
            certificateDTO.setId(certificate.getId());
            certificateDTO.setCertificateName(certificate.getCertificateName());
            certificateDTOS.add(certificateDTO);
        });
        log.info("Return Certificate by name");
        return new ResponseEntity<>(certificates, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<?> createCertificate(@Valid @RequestBody CertificateCreateDTO certificateCreateDTO) {
        log.info("Create Certificate");
        if (certificateService.existsByCertificateName(certificateCreateDTO.getCertificateName())) {
            log.warn("Certificate name already exists");
            return new ResponseEntity<>("Certificate name already exists", HttpStatus.BAD_REQUEST);
        }
        Certificate certificate = new Certificate();
        certificate.setCertificateName(certificateCreateDTO.getCertificateName());
        certificateService.save(certificate);
        log.info("Create Certificate Successfully");
        return new ResponseEntity<>(certificateCreateDTO, HttpStatus.CREATED);
    }
}
