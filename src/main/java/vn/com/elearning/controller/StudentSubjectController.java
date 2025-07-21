package vn.com.elearning.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.dto.SubjectDTO;
import vn.com.elearning.dto.SubjectGetDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.service.StudentService;
import vn.com.elearning.service.SubjectService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("student-subject")
@Slf4j
public class StudentSubjectController {

    @Autowired
    SubjectService subjectService;
    @Autowired
    private StudentService studentService;

    @GetMapping("student/{subjectId}")
    public ResponseEntity<?> getListStudentBySubjectId (@PathVariable int subjectId) {
        log.info("Get Student by Subject ID Method");
        List<Student> students = new ArrayList<>();
        Optional<Subject> optionalSubject = subjectService.findById(subjectId);
        List<String> subjectNames = new ArrayList<>();
        if (optionalSubject.isEmpty()) {
            log.error("Subject Id not exist");
            return new ResponseEntity<>("Subject Id not exist",HttpStatus.NOT_FOUND);
        }

        Subject subject = optionalSubject.get();
        subjectNames.add(subject.getSubjectName());
        students = subject.getStudents();
        List<StudentDTO> returnList = new ArrayList<>();

        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());
            studentDTO.setEmail(student.getEmail());
            studentDTO.setIsActive(student.getIsActive());
            studentDTO.setUsername(student.getUsername());
            studentDTO.setSubjectName(subjectNames);
            returnList.add(studentDTO);
        });
        log.info("List of the student : {}", returnList);
        return new ResponseEntity<>(returnList, HttpStatus.OK);
    }

    @GetMapping("subject/{studentId}")
    public ResponseEntity<?> getSubjectByStudentId(@PathVariable int studentId) {
        log.info("Get Subject by Student ID Method");
        Optional<Student> optionalStudent = studentService.findById(studentId);
        List<Subject> subjects = new ArrayList<>();
        if (optionalStudent.isEmpty()) {
            log.error("Student Id not exist");
            return new ResponseEntity<>("Student Id not exist", HttpStatus.NOT_FOUND);
        }
        Student student = optionalStudent.get();
        List<SubjectGetDTO> subjectGetDTOS = new ArrayList<>();
        subjects = student.getSubjects();

        subjects.forEach(subject -> {
            SubjectGetDTO subjectGetDTO = new SubjectGetDTO();
            subjectGetDTO.setSubjectName(subject.getSubjectName());
            subjectGetDTOS.add(subjectGetDTO);
        });
        log.info("List of the subject : {}", subjectGetDTOS);
        return new ResponseEntity<>(subjectGetDTOS, HttpStatus.OK);
    }
}
