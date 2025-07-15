package vn.com.elearning.entity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "certificate")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int idCertificate;

    @Column(name = "certificate", unique = true, nullable = false, columnDefinition = "VARCHAR(100)")
    String certificate;

    @Column(name = "detail_certificate", unique = false, nullable = false, columnDefinition = "VARCHAR(100)")
    String detailCertificate;
}
