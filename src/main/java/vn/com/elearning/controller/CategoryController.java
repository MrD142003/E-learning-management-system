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
@RequestMapping("categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @PostMapping("create")
    public ResponseEntity<?> createCategory(@RequestBody CategoryCreateDTO categoryCreateDTO) {
        if (categoryCreateDTO.getCategory().equals("")) {
            return new ResponseEntity<>("Ten ko duoc de trong!", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(categoryCreateDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Category> categories = categoryService.getAll();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<?> getByName(@RequestParam(required = false, defaultValue = "") String category) {
        List<Category> categories;
        if (category.isEmpty()) {
            categories = categoryService.getAll();
        } else {
            categories = categoryService.getByCategoryName(category);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

}
