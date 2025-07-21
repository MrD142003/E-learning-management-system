package vn.com.elearning.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentCreateDTO {

    int id;

    @NotBlank(message = "FullName is required!")
    @Size(min = 1, max = 100, message = "FullName length must be 1-100")
    String fullName;

    @NotBlank(message = "Username is required!")
    @Size(min = 2, max = 50, message = "Username length must be 2-50")
    String username;

    @Email(message = "Email is not correct format")
    String email;

    @NotBlank(message = "Password is required!")
    @Size(min = 6, max = 100, message = "Password must be 6-100 characters")
    String password;

    @NotNull(message = "IsActive must be true or false")
    Boolean isActive;

    List<Integer> subjectId;

}
