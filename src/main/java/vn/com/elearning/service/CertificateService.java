package vn.com.elearning.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Certificate;
import vn.com.elearning.repository.CertificateRepository;

import java.util.List;

@Service
public class CertificateService {
    @Autowired
    CertificateRepository certificateRepo;

    public List<Certificate> getAll() {
        return certificateRepo.findAll();
    }

    public List<Certificate> getByName(String certificateName) {
        return certificateRepo.searchByCertificateName(certificateName);
    }

    public boolean existsByCertificateName(String certificateName){
        return certificateRepo.existsByCertificateName(certificateName);
    }
    public boolean save(Certificate certificate) {
        certificateRepo.save(certificate);
        return true;
    }
}
