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
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(unique = true, length = 100, nullable = false)
    String name;

    @Column(columnDefinition = "int unsigned")
    int time;

    @Column(name = "is_deleted")
    Boolean isDeleted;

    @OneToMany(mappedBy = "course")
    List<Lesson> lessons;

    @ManyToOne
    @JoinColumn(name = "category_id")
    Category category;

}
