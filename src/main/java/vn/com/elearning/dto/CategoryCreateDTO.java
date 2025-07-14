package vn.com.elearning.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryCreateDTO {
    String category;
    String detailCategory;
    int idCategory;
}
