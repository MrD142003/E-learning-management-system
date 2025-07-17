package vn.com.elearning.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import vn.com.elearning.dto.StudentDTO;

import java.util.List;

@Data
@Entity
@Table(name = "classentities")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name = "class_name", unique = true, nullable = false, columnDefinition = "VARCHAR(100)")
    String className;

    @ManyToMany
    @JoinTable(name = "student_class_entity",
            joinColumns = @JoinColumn(name = "class_entity_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    List<Student> students;

}
