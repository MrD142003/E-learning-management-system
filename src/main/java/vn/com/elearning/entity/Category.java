package vn.com.elearning.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "category")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    int idCategory;

    @Column(name= "category", unique = false, nullable = false, columnDefinition = "VARCHAR(100)")
    String category;

    @Column(name= "detail_category", unique = false, nullable = false, columnDefinition = "VARCHAR(100)")
    String detailCategory;




}

