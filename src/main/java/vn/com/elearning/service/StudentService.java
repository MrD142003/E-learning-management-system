package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.com.elearning.dto.StudentCreateDTO;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.dto.StudentUpdateDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.repository.StudentRepository;
import vn.com.elearning.repository.SubjectRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class StudentService {

    StudentRepository studentRepo;
    SubjectRepository subjectRepo;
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

    public void create(StudentCreateDTO dto) {

        Student student = modelMapper.map(dto, Student.class);

        if (dto.getSubjectIds() != null && !dto.getSubjectIds().isEmpty()) {
            List<Subject> subjects = dto.getSubjectIds().stream()
                    .map(id -> subjectRepo.findById(id)
                            .orElseThrow(() -> new IllegalArgumentException("Subject not found with ID: " + id)))
                    .toList();
            student.setSubjects(subjects); // Gán thủ công sau khi map

            for (Subject subject : subjects) {
                subject.getStudents().add(student);
            }
        }

        studentRepo.save(student);
    }

    public void update(StudentUpdateDTO studentUpdateDTO) {
        Student student = studentRepo.findById(studentUpdateDTO.getId()).get();
        modelMapper.map(studentUpdateDTO, student);

        if (student.getSubjects() != null) {
            for (Subject oldSubject : student.getSubjects()) {
                oldSubject.getStudents().remove(student);
            }
        }

        List<Subject> subjects = new ArrayList<>();
        if (studentUpdateDTO.getSubjectIds() != null && !studentUpdateDTO.getSubjectIds().isEmpty()) {
             subjects = studentUpdateDTO.getSubjectIds().stream()
                     .filter(Objects::nonNull)
                     .map(id -> subjectRepo.findById(id)
                            .orElseThrow(() -> new IllegalArgumentException("Subject not found with ID: " + id)))
                    .collect(Collectors.toList());

            for (Subject subject : subjects) {
                if (!subject.getStudents().contains(student)) {
                    subject.getStudents().add(student);
                }
            }

        }

        student.setSubjects(subjects);
        studentRepo.save(student);
    }

    public boolean delete(Student student) {
        for (Subject subject : student.getSubjects()) {
            subject.getStudents().remove(student);
        }
        studentRepo.delete(student);
        return true;
    }

    public boolean existsByEmail(String email) {

        return studentRepo.existsByEmail(email);
    }

    public boolean existsByEmailAndIdNot(String email, int id) {

        return studentRepo.existsByEmailAndIdNot(email, id);
    }

    public boolean existsByUsername(String username) {

        return studentRepo.existsByUsername(username);
    }

    public boolean existsByUsernameAndIdNot(String username, int id) {

        return studentRepo.existsByUsernameAndIdNot(username, id);
    }



}



