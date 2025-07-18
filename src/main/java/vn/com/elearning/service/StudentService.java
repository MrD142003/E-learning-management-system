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
    StudentRepository studentRepository;

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public List<Student> getByFullName(String fullName) {
        return studentRepository.getByFullName(fullName);
    }

    public Optional<Student> findById(Integer id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getDataById (int id) {
        return studentRepository.findById(id);
    }
    //not used

    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }


    public void deleteStudentById(Integer id) {
        studentRepository.deleteById(id);
    }

    public void saveStudent(Student student) {
        studentRepository.save(student);
    }
}



