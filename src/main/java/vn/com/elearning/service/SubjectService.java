package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.repository.SubjectRepository;
import java.util.List;
import java.util.Optional;

@Service

@FieldDefaults(level = AccessLevel.PRIVATE)

public class SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;

    public List<Subject> findAll() {
        return subjectRepository.findAll();
    }

    public Optional<Subject> findById(int id) {
        return subjectRepository.findById(id);
    }

    public List<Subject> getAll() {
        return subjectRepository.findAll();
    }

    public List<Subject> getBySubjectName(String subjectName) {
        if (subjectName == null || subjectName.trim().isEmpty()) {
            return subjectRepository.findAll();
        } else {
            return subjectRepository.findBySubjectNameStartingWithIgnoreCase(subjectName);
        }
    }

    public Optional<Subject> findById(Integer id) {
        return subjectRepository.findById(id);
    }

    
}
