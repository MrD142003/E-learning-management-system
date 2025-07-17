package vn.com.elearning.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentCreateDTO {
    String username;
    String password;
    String email;
    String fullName;
    Boolean isActive = true; // Default value for isActive
}
