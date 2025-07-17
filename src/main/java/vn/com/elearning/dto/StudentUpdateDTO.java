package vn.com.elearning.dto;

import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class StudentUpdateDTO {
    String username;
    String email;
    String fullName;
    String password; // Optional, if you want to allow password updates
    Boolean isActive; // Optional, if you want to allow activation status updates
}