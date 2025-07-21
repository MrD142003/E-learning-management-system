package vn.com.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class SubjectDTO {
    int id;

    @NotBlank(message = "Subject Name is required!")
    @Size(min = 2, max = 100, message = "Subject Name length must be 2-100")
    String subjectName;

    List<String> fullNameStudent;
}
