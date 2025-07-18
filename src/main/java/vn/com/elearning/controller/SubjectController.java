package vn.com.elearning.controller;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.SubjectDTO;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.entity.Student;
import vn.com.elearning.service.SubjectService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("subjects")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SubjectController {

    @Autowired
    SubjectService subjectService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Subject> subjects = subjectService.getAll();
        List<SubjectDTO> subjectDTOS = new ArrayList<>();
       subjects.forEach(subject -> {
            SubjectDTO subjectDTO = new SubjectDTO();
            subjectDTO.setId(subject.getId());
            subjectDTO.setSubjectName(subject.getSubjectName());

           List<Student> students = subject.getStudents();
           List<String> fullNameStudents = new ArrayList<>();
           if (students != null) {
               students.forEach(student -> {
                   fullNameStudents.add(student.getFullName());
               });
           }
           subjectDTO.setFullNameStudent(fullNameStudents);

           subjectDTOS.add(subjectDTO);
       });
        return ResponseEntity.ok(subjectDTOS);
    }
    @GetMapping("getBySubjectName")
    public ResponseEntity<?> getBySubjectName(@RequestParam(required = false, defaultValue = "") String subjectName) {
        List<Subject> subjects = subjectService.getBySubjectName(subjectName);
        if (subjects.isEmpty()) {
            return new ResponseEntity<>("Không tìm thấy môn học có tên: " + subjectName, HttpStatus.BAD_REQUEST);
        }
        List<SubjectDTO> subjectDTOS = new ArrayList<>();
        subjects.forEach(subject -> {
            SubjectDTO subjectDTO = new SubjectDTO();
            subjectDTO.setId(subject.getId());
            subjectDTO.setSubjectName(subject.getSubjectName());

            List<Student> students = subject.getStudents();
            List<String> fullNameStudents = new ArrayList<>();
            if (students != null) {
                students.forEach(student -> {
                    fullNameStudents.add(student.getFullName());
                });
            }
            subjectDTO.setFullNameStudent(fullNameStudents);

            subjectDTOS.add(subjectDTO);
        });
        return ResponseEntity.ok(subjectDTOS);

    }
    @GetMapping("getById/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        Optional<Subject> subject = subjectService.findById(id);
        if (subject.isEmpty()) {
            return new ResponseEntity<>("Không tìm thấy môn học có ID: " + id, HttpStatus.BAD_REQUEST);
        }
        SubjectDTO subjectDTO = new SubjectDTO();
        subjectDTO.setId(subject.get().getId());
        subjectDTO.setSubjectName(subject.get().getSubjectName());

        List<Student> students = subject.get().getStudents();
        List<String> fullNames = new ArrayList<>();

        if (students != null) {
            students.forEach(student -> {
                fullNames.add(student.getFullName());
            });
        }
        subjectDTO.setFullNameStudent(fullNames);

        return ResponseEntity.ok(subjectDTO);
    }
}
