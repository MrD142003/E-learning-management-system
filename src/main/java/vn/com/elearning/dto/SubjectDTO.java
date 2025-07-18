package vn.com.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class SubjectDTO {
    int id;

    @NotBlank(message = "Subject Name is required!")
    @Size(min = 1, max = 25, message = "Subject Name length must be 1-25")
    String subjectName;

    List<String> fullNameStudent;
}
