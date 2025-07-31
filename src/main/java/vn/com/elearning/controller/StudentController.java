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
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.dto.StudentUpdateDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.service.StudentService;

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

    @GetMapping
    public ResponseEntity<?> getAll() {
        log.info("Get All Students");
        List<Student> students = studentService.getAll();
        List<StudentDTO> studentDTOS = new ArrayList<>();
        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());
            studentDTO.setUsername(student.getUsername());
            studentDTO.setEmail(student.getEmail());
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
        log.info("Return All students");
        return ResponseEntity.ok(studentDTOS);
    }

    @GetMapping("search")
    public ResponseEntity<?> getByFullName(@RequestParam(required = false, defaultValue = "") String fullName) {
        log.info("Search by full name");
        List<Student> students = studentService.getByFullName(fullName);
        if (students.isEmpty()) {
            log.warn("No students found with full name containing: '{}'", fullName);
            return new ResponseEntity<>("No student found with fullName: " + fullName, HttpStatus.BAD_REQUEST);
        }
        List<StudentDTO> studentDTOS = new ArrayList<>();
        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());
            studentDTO.setUsername(student.getUsername());
            studentDTO.setEmail(student.getEmail());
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
        log.info("Return student by full name");
        return ResponseEntity.ok(studentDTOS);

    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        log.info("Search by id student");
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            log.warn("No students found with id: '{}'", id);
            return new ResponseEntity<>("No student found with ID: " + id, HttpStatus.BAD_REQUEST);
        }
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.get().getId());
        studentDTO.setFullName(student.get().getFullName());
        studentDTO.setUsername(student.get().getUsername());
        studentDTO.setEmail(student.get().getEmail());
        studentDTO.setIsActive(student.get().getIsActive());

        List<Subject> subjects = student.get().getSubjects();
        List<String> subjectNames = new ArrayList<>();

        if (subjects != null) {
            subjects.forEach(subject -> {
                subjectNames.add(subject.getSubjectName());
            });
        }
        studentDTO.setSubjectName(subjectNames);
        log.info("Return student by id ");
        return ResponseEntity.ok(studentDTO);

    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody StudentCreateDTO studentCreateDTO) {
        log.info("Create Student");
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

        studentService.save(student);
        log.info("Create new student, username = " + studentCreateDTO.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body("Create student successfully");
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable Integer id,
                                    @Valid @RequestBody StudentUpdateDTO studentUpdateDTO) {
        log.info("Updating student with ID = " + id);
        Optional<Student> studentOptional = studentService.findById(id);
        if (studentOptional.isEmpty()) {
            log.warn("Student not found");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Student not found");
        }

        Student student = studentOptional.get();
        if (!student.getEmail().equals(studentUpdateDTO.getEmail()) &&
                studentService.existsByEmail(studentUpdateDTO.getEmail())) {
            log.warn("Check email exist");
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }

        student.setFullName(studentUpdateDTO.getFullName());
        student.setUsername(studentUpdateDTO.getUsername());
        student.setEmail(studentUpdateDTO.getEmail());
        student.setPassword(studentUpdateDTO.getPassword());
        student.setIsActive(studentUpdateDTO.getIsActive());

        studentService.update(student);
        log.info("Update student, id = {}", id);
        return ResponseEntity.ok("Update student successfully");
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        log.info("Delete student with id = " + id);
        Optional<Student> studentOptional = studentService.findById(id);
        if (studentOptional.isEmpty()) {
            log.warn("Student not found");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Student not found");
        }
        Student student = studentOptional.get();
        if (student.getSubjects() != null) {
            student.getSubjects().forEach(subject ->
                    subject.getStudents().remove(student));
            student.setSubjects(null);
        }
        studentService.delete(student);
        log.info("Deleted student, id = {}", id);
        return ResponseEntity.ok("Delete student successfully");
    }

}
