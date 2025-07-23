package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Category;
import vn.com.elearning.repository.CategoryRepository;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepo;

    public List<Category> getAll() {
        return categoryRepo.findAll();
    }

    public List<Category> getByName(String categoryName) {
        return categoryRepo.searchByCategoryName(categoryName);
    }

    public boolean existsByCategoryName(String categoryName){
        return categoryRepo.existsByCategoryName(categoryName);
    }

    public boolean save(Category category) {
        categoryRepo.save(category);
        return true;
    }
}
