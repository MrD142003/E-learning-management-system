package vn.com.elearning.dto;


import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults (level = AccessLevel.PRIVATE)
public class StudentDTO {
    String name;
    String email;
    String username;
//
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.Size;
//import lombok.Data;
//
//import java.util.List;
//
//@Data
//public class StudentDTO {
//
//    int id;
//
//    @NotBlank(message = "FullName is required!")
//    @Size(min = 1, max = 25, message = "FullName length must be 1-25")
//    String fullName;
//
//    @NotBlank(message = "Username is required!")
//    @Size(min = 2, max = 10, message = "Username length must be 2-10")
//    String username;
//
//    @Email(message = "Email is not correct format")
//    String email;
//
//    @NotBlank(message = "Password is required!")
//    @Size(min = 6, max = 20, message = "Password must be 6-20 characters")
//    private String password;
//
//    @NotNull(message = "IsActive must be true or false")
//    private Boolean isActive;
//
//
//    List<String> subjectName;

}
