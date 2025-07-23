package vn.com.elearning.controller;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.CategoryCreateDTO;
import vn.com.elearning.dto.CategoryDTO;
import vn.com.elearning.entity.Category;
import vn.com.elearning.service.CategoryService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("categories")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Slf4j
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        log.info("Search All Categories");
        List<Category> categories = categoryService.getAll();
        List<CategoryDTO> categoryDTOS = new ArrayList<>();

        if (categories.isEmpty()) {
            log.warn("Category list is empty");
            return new ResponseEntity<>(categoryDTOS, HttpStatus.OK);
        }

        categories.forEach(category -> {
            CategoryDTO categoryDTO = new CategoryDTO();
            categoryDTO.setId(category.getId());
            categoryDTO.setCategoryName(category.getCategoryName());
            categoryDTOS.add(categoryDTO);
        });
        log.info("Return All Categories");
        return new ResponseEntity<>(categoryDTOS, HttpStatus.OK);
    }

    @GetMapping("search")
    public ResponseEntity<?> getByName(@RequestParam(required = false, defaultValue = "") String categoryName) {
        log.info("Search category by name: {}", categoryName);
        List<Category> categories = categoryService.getByName(categoryName);
        List<CategoryDTO> categoryDTOS = new ArrayList<>();

        if (categories.isEmpty()) {
            log.info("No category found with category name containing: '{}'", categoryName);
            return new ResponseEntity<>(categoryDTOS, HttpStatus.OK);
        }

        categories.forEach(category -> {
            CategoryDTO categoryDTO = new CategoryDTO();
            categoryDTO.setId(category.getId());
            categoryDTO.setCategoryName(category.getCategoryName());
            categoryDTOS.add(categoryDTO);
        });

        log.info("Return categories found with name: '{}'", categoryName);
        return new ResponseEntity<>(categoryDTOS, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<?> createCategory(@Valid @RequestBody CategoryCreateDTO categoryCreateDTO) {
        log.info("Create Category");
        if (categoryService.existsByCategoryName(categoryCreateDTO.getCategoryName())) {
            log.warn("Category name already exists");
            return new ResponseEntity<>("Category name already exists", HttpStatus.BAD_REQUEST);
        }
        Category category = new Category();
        category.setCategoryName(categoryCreateDTO.getCategoryName());
        categoryService.save(category);
        log.info("Create Category Success");
        return new ResponseEntity<>(categoryCreateDTO, HttpStatus.CREATED);
    }



}
