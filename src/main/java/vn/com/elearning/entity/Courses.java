package vn.com.elearning.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "courses")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(unique = true, length = 100, nullable = false)
    String name;
    @Column(columnDefinition = "int unsigned")
    int time;

    @OneToMany(mappedBy = "course")
    List<Lessons> lessons;
}
