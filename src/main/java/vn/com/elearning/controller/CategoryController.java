package vn.com.elearning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.CategoryCreateDTO;
import vn.com.elearning.entity.Category;
import vn.com.elearning.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @PostMapping("createCategory")
    public ResponseEntity<?> getAll() {
        List<Category> categories = categoryService.getAll();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("detailCategory")
    public ResponseEntity<?> getByDetailCategory(@RequestParam(required = false, defaultValue = "") String detailCategory) {
        List<Category> categories;
        if (detailCategory.isEmpty()) {
            categories = categoryService.getAll();
        } else {
            categories = categoryService.findByDetailCategory(detailCategory);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

}
