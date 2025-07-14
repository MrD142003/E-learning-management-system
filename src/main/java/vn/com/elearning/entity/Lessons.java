package vn.com.elearning.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name="lessons")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Lessons {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(nullable = false, length = 100, unique = true)
    String course;
    @Column(columnDefinition = "int unsigned")
    int time;
    String description;

    @ManyToOne
    @JoinColumn(name = "course_id")
    Courses courses;
}
