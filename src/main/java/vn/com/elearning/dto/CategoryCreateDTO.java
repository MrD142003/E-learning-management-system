package vn.com.elearning.dto;

import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryCreateDTO {

    @Size(min = 1, max = 100, message = "CategoryName length must be 1-100")
    String categoryName;

}
