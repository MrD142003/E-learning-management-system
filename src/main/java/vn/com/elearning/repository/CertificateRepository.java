package vn.com.elearning.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Certificate;
import java.util.List;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Integer> {
    @Query("FROM Certificate WHERE certificate = :certificate")
    List<Certificate> getCertificateBy(String certificate);

    @Query("FROM Certificate WHERE detailCertificate = :detailCertificate")
    List<Certificate> getDetailCertificateBy(String detailCertificate);
}