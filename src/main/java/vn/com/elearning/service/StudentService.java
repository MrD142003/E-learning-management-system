package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class StudentService {

    StudentRepository studentRepo;
    ModelMapper modelMapper;

    public Page<StudentDTO> getAll(Pageable pageable) {
        return studentRepo.findAll(pageable)
                .map(student -> {
                    StudentDTO dto = modelMapper.map(student, StudentDTO.class);

                    if (student.getSubjects() != null) {
                        List<String> subjectNames = student.getSubjects().stream()
                                .map(s -> s.getSubjectName())
                                .toList();
                        dto.setSubjectName(subjectNames);
                    }

                    return dto;
                });
    }

    public Page<StudentDTO> findByFullName(String fullName, Pageable pageable) {
        return studentRepo.findByFullName(fullName, pageable)
                .map(student -> {
                    StudentDTO dto = modelMapper.map(student, StudentDTO.class);

                    if (student.getSubjects() != null) {
                        List<String> subjectNames = student.getSubjects().stream()
                                .map(s -> s.getSubjectName())
                                .toList();
                        dto.setSubjectName(subjectNames);
                    }

                    return dto;
                });
    }

    public Optional<StudentDTO> findByIdStudent(Integer id) {
        return studentRepo.findById(id).map(student -> {
            StudentDTO dto = modelMapper.map(student, StudentDTO.class);

            if (student.getSubjects() != null) {
                List<String> subjectNames = student.getSubjects().stream()
                        .map(s -> s.getSubjectName())
                        .toList();
                dto.setSubjectName(subjectNames);
            }

            return dto;
        });
    }

    public List<Student> findAll() {
        return studentRepo.findAll();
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



