package vn.com.elearning.dto;

import lombok.Data;

import java.util.List;

@Data
public class ClassEntityDTO {
    int id;

    String className;

    List<String> fullNameStudent;
}
