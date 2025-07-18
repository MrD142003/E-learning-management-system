package vn.com.elearning.dto;

import lombok.Data;

import java.util.List;

@Data
public class StudentDTO {

    int id;

    String fullName;

    List<String> classEntityName;
}
