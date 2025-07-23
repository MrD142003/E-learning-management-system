package vn.com.elearning.dto;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CertificateCreateDTO {

    @Size(min = 1, max = 100, message = "CertificateName length must be 1-100")
    String certificateName;


}
