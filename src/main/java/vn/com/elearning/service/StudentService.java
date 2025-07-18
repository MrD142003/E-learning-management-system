package vn.com.elearning.service;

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
public class StudentService {
    @Autowired
    StudentRepository studentRepo;

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }


    public Optional<Student> getDataById (int id) {
        return studentRepo.findById(id);
    }
    //not used
    public List<Student> findByName(String fullName) {
        return studentRepo.findByName(fullName);
    }

    public Optional<Student> findByUsername(String username) {
        return studentRepo.findByUsername(username);
    }

    public Optional<Student> findByEmail(String email) {
        return studentRepo.findByEmail(email);
    }
    public Optional<Student> findById(Integer id) {
        return studentRepo.findById(id);
    }

    public void deleteStudentById(Integer id) {
        studentRepo.deleteById(id);
    }

    public void saveStudent(Student student) {
        studentRepo.save(student);
    }
}

