package vn.com.elearning.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table (name = "students")
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // thừa từ khoá private => sửa
    int id;

    @Column(name = "username" ,unique = true, nullable = false, columnDefinition = "varchar(50)")
    String username;

    // thiếu column definition
    @Column(name = "password" , nullable = false, columnDefinition = "varchar(100)")
    String password;

    @Column(name = "email", unique = true ,nullable = false, columnDefinition = "varchar(100)")
    String email;

    @Column(name = "full_name", nullable = false, columnDefinition = "varchar(100)")
    String fullName;

    // thiếu isActive
    @Column(name = "is_active", nullable = false, columnDefinition = "boolean default true")
    Boolean isActive = true;

    @ManyToMany (mappedBy = "students")
    List<Subject> subjects = new ArrayList<>();
}


