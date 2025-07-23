package vn.com.elearning.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Certificate;

import java.util.List;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Integer> {

    @Query("FROM Certificate s WHERE s.certificateName LIKE CONCAT('%', :certificateName, '%')")
    List<Certificate> searchByCertificateName(@Param("certificateName") String certificateName);

    boolean existsByCertificateName(String certificateName);
}