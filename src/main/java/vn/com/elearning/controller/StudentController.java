package vn.com.elearning.controller;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.StudentCreateDTO;
import vn.com.elearning.dto.StudentUpdateDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.service.StudentService;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.service.SubjectService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("students")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Slf4j
public class StudentController {

    @Autowired
    StudentService studentService;

    @Autowired
    SubjectService subjectService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Student> students = studentService.getAll();
        List<StudentDTO> studentDTOS = new ArrayList<>();
        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setFullName(student.getFullName());
            studentDTO.setUsername(student.getUsername());
            studentDTO.setEmail(student.getEmail());
            studentDTO.setPassword(student.getPassword());
            studentDTO.setIsActive(student.getIsActive());

            List<Subject> subjects = student.getSubjects();
            List<String> subjectNames = new ArrayList<>();
            if (subjects != null) {
                subjects.forEach(subject -> {
                    subjectNames.add(subject.getSubjectName());
                });
            }
            studentDTO.setSubjectName(subjectNames);
            studentDTOS.add(studentDTO);
        });
        log.info("Return list students");
        return ResponseEntity.ok(studentDTOS);
    }

    @GetMapping("search")
    public ResponseEntity<?> getByFullName(@Valid @RequestParam(required = false, defaultValue = "") String fullName) {
        List<Student> students = studentService.getByFullName(fullName);
        if (students.isEmpty()) {
            log.warn("Return list empty");
            return new ResponseEntity<>("Khong tim thay sinh vien co ten: " + fullName, HttpStatus.BAD_REQUEST);
        }
        List<StudentDTO> studentDTOS = new ArrayList<>();
        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setFullName(student.getFullName());
            studentDTO.setUsername(student.getUsername());
            studentDTO.setEmail(student.getEmail());
            studentDTO.setPassword(student.getPassword());
            studentDTO.setIsActive(student.getIsActive());

            List<Subject> subjects = student.getSubjects();
            List<String> subjectNames = new ArrayList<>();
            if (subjects != null) {
                subjects.forEach(subject -> {
                    subjectNames.add(subject.getSubjectName());
                });
            }
            studentDTO.setSubjectName(subjectNames);
            studentDTOS.add(studentDTO);
        });
        log.info("Search by name student");
        return ResponseEntity.ok(studentDTOS);

    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@Valid @PathVariable Integer id) {
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            log.warn("Return list empty");
            return new ResponseEntity<>("Không tìm thấy sinh viên có ID: " + id, HttpStatus.BAD_REQUEST);
        }
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setFullName(student.get().getFullName());
        studentDTO.setUsername(student.get().getUsername());
        studentDTO.setEmail(student.get().getEmail());
        studentDTO.setPassword(student.get().getPassword());
        studentDTO.setIsActive(student.get().getIsActive());

        List<Subject> subjects = student.get().getSubjects();
        List<String> subjectNames = new ArrayList<>();

        if (subjects != null) {
            subjects.forEach(subject -> {
                subjectNames.add(subject.getSubjectName());
            });
        }
        studentDTO.setSubjectName(subjectNames);
        log.info("Search by id student ");
        return ResponseEntity.ok(studentDTO);

    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody StudentCreateDTO studentCreateDTO) {
        if (studentService.existsByEmail(studentCreateDTO.getEmail())) {
            log.warn("Check email exist");
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email already exists");
        }
        Student student = new Student();
        student.setFullName(studentCreateDTO.getFullName());
        student.setUsername(studentCreateDTO.getUsername());
        student.setEmail(studentCreateDTO.getEmail());
        student.setPassword(studentCreateDTO.getPassword());
        student.setIsActive(studentCreateDTO.getIsActive());

        List<Subject> subjects = new ArrayList<>();
        if (studentCreateDTO.getSubjectId() != null) {
            for (Integer subjectId : studentCreateDTO.getSubjectId()) {
                Optional<Subject> subjectOptional = subjectService.findById(subjectId);
                if (subjectOptional.isEmpty()) {
                    log.warn("Check subject exist");
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("Subject not found with ID: " + subjectId);
                }

                Subject subject = subjectOptional.get();

                if (subject.getStudents() == null) {
                    subject.setStudents(new ArrayList<>());
                }

                if (!subject.getStudents().contains(student)) {
                    subject.getStudents().add(student);
                }

                subjects.add(subject);
            }
        }

        student.setSubjects(subjects);

        studentService.save(student);
        log.info("Create new student, username = " + studentCreateDTO.getUsername());
        return ResponseEntity.ok("Create student successfully");
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@Valid @PathVariable Integer id,
                                    @RequestBody StudentUpdateDTO studentUpdateDTO) {
        Optional<Student> studentOptional = studentService.findById(id);
        if (studentOptional.isEmpty()) {
            log.warn("Check student exist");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }

        Student student = studentOptional.get();
        if (!student.getEmail().equals(studentUpdateDTO.getEmail()) &&
                studentService.existsByEmail(studentUpdateDTO.getEmail())) {
            log.warn("Check email exist");
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }
        student.setId(id);
        student.setFullName(studentUpdateDTO.getFullName());
        student.setUsername(studentUpdateDTO.getUsername());
        student.setEmail(studentUpdateDTO.getEmail());
        student.setPassword(studentUpdateDTO.getPassword());
        student.setIsActive(studentUpdateDTO.getIsActive());

        List<Subject> subjects = new ArrayList<>();
        if (studentUpdateDTO.getSubjectId() != null) {
            for (Integer subjectId : studentUpdateDTO.getSubjectId()) {
                Optional<Subject> subjectOptional = subjectService.findById(subjectId);
                if (subjectOptional.isEmpty()) {
                    log.warn("Check subject exist");
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("Subject not found with ID: " + subjectId);
                }

                Subject subject = subjectOptional.get();

                if (subject.getStudents() == null) {
                    subject.setStudents(new ArrayList<>());
                }

                if (!subject.getStudents().contains(student)) {
                    subject.getStudents().add(student);
                }

                subjects.add(subject);
            }
        }

        student.setSubjects(subjects);
        studentService.update(student);
        log.info("Update student, id = {}", id);
        return ResponseEntity.ok("Update student successfully");
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        log.info("Delete student with id = " + id);
        Optional<Student> studentOptional = studentService.findById(id);
        if (studentOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        Student student = studentOptional.get();
        if (student.getSubjects() != null) {
            student.getSubjects().forEach(subject ->
                    subject.getStudents().remove(student));
            student.setSubjects(null);
        }
        studentService.delete(student);
        log.info("Deleted student, id = ", id);
        return ResponseEntity.ok("Delete student successfully");
    }

}
