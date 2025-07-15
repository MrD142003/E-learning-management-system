package vn.com.elearning.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Certificate;
import vn.com.elearning.repository.CertificateRepository;

import java.util.List;

@Service
public class CertificateService {
    @Autowired
    private CertificateRepository certificateRepository;

    public List<Certificate> getAll() {
        return certificateRepository.findAll();
    }

    public List<Certificate> findByCertificateName (String certificate) {
        return certificateRepository.getCertificateBy(certificate);
    }

    public List<Certificate> findByDetailCertificate(String detailCertificate) {
        return  certificateRepository.getDetailCertificateBy(detailCertificate);
    }

}
