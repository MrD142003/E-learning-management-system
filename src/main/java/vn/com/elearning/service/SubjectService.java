package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.com.elearning.dto.SubjectCreateDTO;
import vn.com.elearning.dto.SubjectDTO;
import vn.com.elearning.dto.SubjectUpdateDTO;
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

public class SubjectService {

    SubjectRepository subjectRepo;
    StudentRepository studentRepo;
    ModelMapper modelMapper;

    public Page<SubjectDTO> getAll(Pageable pageable) {
        return subjectRepo.findAll(pageable)
                .map(subject -> {
                    SubjectDTO dto = modelMapper.map(subject, SubjectDTO.class);

                    if (subject.getStudents() != null) {
                        List<String> fullNameStudents = subject.getStudents().stream()
                                .map(s -> s.getFullName())
                                .toList();
                        dto.setFullNameStudents(fullNameStudents);
                    }

                    return dto;
                });
    }

    public Page<SubjectDTO> findBySubjectName(String subjectName, Pageable pageable) {
        return subjectRepo.findBySubjectName(subjectName, pageable)
                .map(subject -> {
                    SubjectDTO dto = modelMapper.map(subject, SubjectDTO.class);

                    if (subject.getStudents() != null) {
                        List<String> fullNameStudents = subject.getStudents().stream()
                                .map(s -> s.getFullName())
                                .toList();
                        dto.setFullNameStudents(fullNameStudents);
                    }

                    return dto;
                });
    }

    public void create(SubjectCreateDTO dto) {

        Subject subject = modelMapper.map(dto, Subject.class);

        if (dto.getStudentIds() != null && !dto.getStudentIds().isEmpty()) {
            List<Student> students = dto.getStudentIds().stream()
                    .map(id -> studentRepo.findById(id)
                            .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id)))
                    .toList();
            subject.setStudents(students);

            for (Student student : students) {
                student.getSubjects().add(subject);
            }
        }

        subjectRepo.save(subject);
    }

    public void update(SubjectUpdateDTO subjectUpdateDTO) {
        Subject subject = subjectRepo.findById(subjectUpdateDTO.getId()).get();
        modelMapper.map(subjectUpdateDTO, subject);

        if (subject.getStudents() != null) {
            for (Student oldStudent : subject.getStudents()) {
                oldStudent.getSubjects().remove(subject);
            }
        }

        List<Student> students = new ArrayList<>();
        if (subjectUpdateDTO.getStudentIds() != null && !subjectUpdateDTO.getStudentIds().isEmpty()) {
            students = subjectUpdateDTO.getStudentIds().stream()
                    .filter(Objects::nonNull)
                    .map(id -> studentRepo.findById(id)
                            .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id)))
                    .collect(Collectors.toList());

            for (Student student : students) {
                if (!student.getSubjects().contains(subject)) {
                    student.getSubjects().add(subject);
                }
            }

        }

        subject.setStudents(students);
        subjectRepo.save(subject);
    }

    public boolean delete(Subject subject) {
        for (Student student : subject.getStudents()) {
            student.getSubjects().remove(subject);
        }
        subjectRepo.delete(subject);
        return true;
    }

    public boolean existsBySubjectNameAndIdNot(String subjectName, Integer id) {

        return subjectRepo.existsBySubjectNameAndIdNot(subjectName, id);
    }

    public List<Subject> findAll() {

        return subjectRepo.findAll();
    }

    public Optional<Subject> findById(int id) {

        return subjectRepo.findById(id);
    }







    
}
