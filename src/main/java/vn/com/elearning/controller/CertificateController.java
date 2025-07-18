package vn.com.elearning.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.CertificateCreateDTO;
import vn.com.elearning.entity.Certificate;
import vn.com.elearning.service.CertificateService;

import java.util.List;

@RestController
@RequestMapping("certificates")
public class CertificateController {
    @Autowired
    private CertificateService certificateService;
    @PostMapping()
    public ResponseEntity<?> createCertificate(@RequestBody CertificateCreateDTO certificateCreateDTO) {
        if (certificateCreateDTO.getCertificateName().equals("")) {
            return new ResponseEntity<>("Ten ko duoc de trong!", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(certificateCreateDTO, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Certificate> certificates = certificateService.getAll();
        return new ResponseEntity<>(certificates, HttpStatus.OK);
    }

    @GetMapping("search")
    public ResponseEntity<?> getByNameCertificate(@RequestParam(required = false, defaultValue = "") String certificate) {
        List<Certificate> certificates;
        if (certificate.isEmpty()) {
            certificates = certificateService.getAll();
        } else {
            certificates = certificateService.getByName(certificate);
        }
        return new ResponseEntity<>(certificates, HttpStatus.OK);
    }

}
