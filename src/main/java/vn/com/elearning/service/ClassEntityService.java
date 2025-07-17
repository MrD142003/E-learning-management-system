package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.ClassEntity;
import vn.com.elearning.repository.ClassEntityRepository;

import java.util.List;
import java.util.Optional;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ClassEntityService {
    @Autowired
    private ClassEntityRepository classEntityRepository;

    public List<ClassEntity> getAll() {
        return classEntityRepository.findAll();
    }
    public List<ClassEntity> getByClassName(String className) {
        return classEntityRepository.getByClassName(className);
    }
    public Optional<ClassEntity> findById(Integer id) {
        return classEntityRepository.findById(id);
    }
}
