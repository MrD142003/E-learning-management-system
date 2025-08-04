package vn.com.elearning.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class SubjectCreateDTO {

    int id;

    @Size(min = 2, max = 100, message = "Subject Name length must be 2-100")
    String subjectName;

    List<Integer> studentIds;;
}
