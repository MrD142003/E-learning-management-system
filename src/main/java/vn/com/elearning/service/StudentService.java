package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Student;
import vn.com.elearning.repository.StudentRepository;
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

    public Student save(Student student) {
        return studentRepo.save(student);
    }

    public boolean update(Student student) {
        studentRepo.save(student);
        return true;
    }
    public boolean existsByEmail(String email) {return studentRepo.existsByEmail(email); }

    public boolean delete(Student student) {
        studentRepo.delete(student);
        return true;
    }

}



