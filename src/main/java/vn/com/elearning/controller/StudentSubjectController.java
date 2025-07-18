package vn.com.elearning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.StudentCreateDTO;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.Courses;
import vn.com.elearning.entity.Student;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.service.CourseService;
import vn.com.elearning.service.StudentService;
import vn.com.elearning.service.SubjectService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("student-subject")
public class StudentSubjectController {

    @Autowired
    SubjectService subjectService;
    @Autowired
    StudentService studentService;
    @Autowired
    private CourseService courseService;

    @GetMapping("student/{subject_id}")
    public ResponseEntity<?> getListStudentBySubjectId (@PathVariable int subjectId) {
        List<Student> students = new ArrayList<>();
        Optional<Subject> optionalSubject = subjectService.findById(subjectId);
        if (optionalSubject.isEmpty()) {
            return new ResponseEntity<>("Subject Id not exist",HttpStatus.NOT_FOUND);
        }
        students = optionalSubject.get().getStudents();
        List<StudentDTO> returnList = new ArrayList<>();

        students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setName(student.getFullName());
            studentDTO.setEmail(student.getEmail());
            studentDTO.setUsername(student.getUsername());
            returnList.add(studentDTO);

        });
        return new ResponseEntity<>(returnList, HttpStatus.OK);
    }

    @DeleteMapping("student/{student_id}/{subject_id}")
    public ResponseEntity<?> deleteStudentBySubjectId (@PathVariable int studentId,
                                                       @PathVariable int subjectId) {
        Optional<Subject> subjectOptional = subjectService.findById(subjectId);
        List<Student> students = new ArrayList<>();
        students =  subjectOptional.get().getStudents();

        students.forEach(student -> {
            if (student.getId() == studentId) {
                Optional<Student> optionalStudent = studentService.findById(studentId);
            }
        });
         return new ResponseEntity<>("Delete Successful", HttpStatus.OK);
    }
}
