package vn.com.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class SubjectGetDTO {
    @NotBlank(message = "Subject Name cannot be blank")
    String subjectName;

}
