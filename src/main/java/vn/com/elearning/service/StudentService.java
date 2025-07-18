package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.ResourceTransactionManager;
import vn.com.elearning.entity.Student;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.repository.StudentRepository;
import vn.com.elearning.repository.SubjectRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentService {
    @Autowired
    StudentRepository studentRepo;
    public List<Student> getAll() {
        return studentRepo.findAll();
    }

    public List<Student> getByFullName(String fullName) {

        if (fullName == null || fullName.trim().isEmpty()) {
            return studentRepo.findAll();
        } else {
            return studentRepo.findByFullNameStartingWithIgnoreCase(fullName);
        }
    }

    public Optional<Student> findById(Integer id) {
        return studentRepo.findById(id);
    }

}



