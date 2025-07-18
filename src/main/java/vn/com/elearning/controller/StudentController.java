package vn.com.elearning.controller;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.StudentCreateDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.service.StudentService;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.Subject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("students")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Student> students = studentService.getAll();
        List<StudentDTO> studentDTOS = new ArrayList<>();
        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());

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
        return ResponseEntity.ok(studentDTOS);
    }

    @GetMapping("search")
    public ResponseEntity<?> getByFullName(@RequestParam(required = false, defaultValue = "") String fullName) {
        List<Student> students = studentService.getByFullName(fullName);
        if (students.isEmpty()) {
            return new ResponseEntity<>("Khong tim thay sinh vien co ten: " + fullName, HttpStatus.BAD_REQUEST);
        }
        List<StudentDTO> studentDTOS = new ArrayList<>();
        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());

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
        return ResponseEntity.ok(studentDTOS);

    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            return new ResponseEntity<>("Không tìm thấy sinh viên có ID: " + id, HttpStatus.BAD_REQUEST);
        }
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.get().getId());
        studentDTO.setFullName(student.get().getFullName());

        List<Subject> subjects = student.get().getSubjects();
        List<String> subjectNames = new ArrayList<>();

        if (subjects != null) {
            subjects.forEach(subject -> {
                subjectNames.add(subject.getSubjectName());
            });
        }
        studentDTO.setSubjectName(subjectNames);

        return ResponseEntity.ok(studentDTO);

    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody StudentCreateDTO studentCreateDTO) {
        Student student = new Student();
        student.setFullName(studentCreateDTO.getFullName());
        student.setUsername(studentCreateDTO.getUsername());
        student.setEmail(studentCreateDTO.getEmail());
        student.setPassword(studentCreateDTO.getPassword());
        student.setIsActive(studentCreateDTO.getIsActive());

        List<Subject> subjects = new ArrayList<>();
        if (studentCreateDTO.getSubjectId() != null) {
            for (Integer subjectId : studentCreateDTO.getSubjectId()) {
                Subject subject = new Subject();
                subject.setId(subjectId);
                subjects.add(subject);
            }
        }

        student.setSubjects(subjects);

        studentService.save(student);
        return ResponseEntity.ok("Create student successfully");
    }

}
