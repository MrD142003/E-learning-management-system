package vn.com.elearning.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class StudentDTO {

    int id;

    @Size(min = 1, max = 100, message = "FullName length must be 1-100")
    String fullName;

    @Size(min = 2, max = 50, message = "Username length must be 2-50")
    String username;

    @Email(message = "Email is not correct format")
    String email;

    @NotNull(message = "IsActive must be true or false")
    Boolean isActive;


    List<String> subjectName;

}
