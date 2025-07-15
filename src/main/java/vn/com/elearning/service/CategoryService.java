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
    CategoryRepository categoryRepository;
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public List<Category> findByCategoryName(String category) {
        return categoryRepository.getDetailCategoryBy(category);
    }
    public List<Category> findByDetailCategory(String detailCategory) {
        return categoryRepository.getDetailCategoryBy(detailCategory);
    }
}
