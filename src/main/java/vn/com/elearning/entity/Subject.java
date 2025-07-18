package vn.com.elearning.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "subjects")
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(name = "subject_name", nullable = false, unique = true, columnDefinition = "VARCHAR(50)")
    String subjectName;

    @ManyToMany
            @JoinTable(joinColumns =  @JoinColumn (name = "subject_id"),
                  inverseJoinColumns = @JoinColumn (name = "student_id")
            )
    List<Student> students;
//@Table(name = "subjects")
//@FieldDefaults(level = AccessLevel.PRIVATE)
//public class Subject {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    int id;
//
//    @Column(name = "subject_name", unique = true, nullable = false, columnDefinition = "VARCHAR(100)")
//    String subjectName;
//
//    @ManyToMany
//    @JoinTable(name = "student_subject",
//            joinColumns = @JoinColumn(name = "subject_id"),
//            inverseJoinColumns = @JoinColumn(name = "student_id")
//    )
//    List<Student> students;
}
