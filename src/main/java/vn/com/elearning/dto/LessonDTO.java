package vn.com.elearning.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LessonDTO {
    int id;

    @NotBlank(message = "name is required !")
    @Size(min = 2, max = 100)
    String lessonName;

    @Min(value = 0, message = "Time must be higher than 0")
    int time;

    String description;

    String course;
}
