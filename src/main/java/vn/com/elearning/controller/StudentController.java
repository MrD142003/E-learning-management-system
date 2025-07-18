package vn.com.elearning.controller;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import vn.com.elearning.dto.StudentCreateDTO;
import vn.com.elearning.dto.StudentUpdateDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.service.StudentService;

import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.ClassEntity;
import vn.com.elearning.entity.Student;
import vn.com.elearning.service.StudentService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("students")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("{name}")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> students = studentService.getAll();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getDataById(@PathVariable Integer id) {
        Optional<Student> opStudent = studentService.getDataById(id);
        if (opStudent.isEmpty()) {
            return new ResponseEntity<>("Student Not Found, id = " + id, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(opStudent.get(), HttpStatus.OK);
    }

    // bỏ /create
    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody StudentCreateDTO studentDTO) {// studentDTO mới đúng
        String username = studentDTO.getUsername();

        Optional<Student> studentOptional = studentService.findByUsername(username);
        if (studentOptional.isPresent()) {
            return new ResponseEntity<>("Username Already Exists: " + username, HttpStatus.BAD_REQUEST);
        }
        // kiểm tra email
        String email = studentDTO.getEmail();
        Optional<Student> emailOptional = studentService.findByEmail(email);
        if (emailOptional.isPresent()) {
            return new ResponseEntity<>("Email Already Exists: " + email, HttpStatus.BAD_REQUEST);
        }

        //check empty
        if  (studentDTO.getPassword() == null || studentDTO.getPassword().isEmpty() ) {
            return new ResponseEntity<>("Password is required", HttpStatus.BAD_REQUEST);
        }
        if (studentDTO.getFullName() == null || studentDTO.getFullName().isEmpty()) {
            return new ResponseEntity<>("Full Name is required", HttpStatus.BAD_REQUEST);
        }
        Student student = new Student();
        student.setUsername(studentDTO.getUsername());
        student.setPassword(studentDTO.getPassword());
        student.setEmail(studentDTO.getEmail());
        student.setFullName(studentDTO.getFullName());
        student.setActive(studentDTO.getIsActive());

        studentService.saveStudent(student);

        return new ResponseEntity<>("Created Successfully", HttpStatus.CREATED);
    }

    // xoá sv chi truyền 1 id thôi và truền trên path
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id) {
        Optional<Student> optionalStudent = studentService.findById(id);
        if (optionalStudent.isEmpty()) {
            return new ResponseEntity<>("Student Not Exist", HttpStatus.NOT_FOUND);
        }

        studentService.deleteStudentById(id);

        return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
    }

    // path /{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@RequestBody StudentUpdateDTO updateStudent,
                                           @PathVariable Integer id) {
        Optional<Student> opStudent = studentService.findById(id);
        if (opStudent.isEmpty()) {
            return new ResponseEntity<>("Student Not Found", HttpStatus.NOT_FOUND);
        }

        Student student = opStudent.get();
        student.setUsername(updateStudent.getUsername());
        student.setPassword(updateStudent.getPassword());
        student.setEmail(updateStudent.getEmail());
        student.setFullName(updateStudent.getFullName());
        student.setActive(updateStudent.getIsActive());

        studentService.saveStudent(student);

        return new ResponseEntity<>("Updated Successfully", HttpStatus.OK);
    }

    //branch-hung
    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Student> students = studentService.getAll();
        List<StudentDTO> studentDTOS = new ArrayList<>();
       students.forEach(student -> {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());

           List<ClassEntity> classEntities = student.getClassEntities();
           List<String> classNames = new ArrayList<>();
           if (classEntities != null) {
               classEntities.forEach(classEntity -> {
                   classNames.add(classEntity.getClassName());
               });
           }
           studentDTO.setClassEntityName(classNames);
           studentDTOS.add(studentDTO);
       });
       return ResponseEntity.ok(studentDTOS);
    }
    @GetMapping("getByFullName")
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

            List<ClassEntity> classEntities = student.getClassEntities();
            List<String> classNames = new ArrayList<>();
            if (classEntities != null) {
                classEntities.forEach(classEntity -> {
                    classNames.add(classEntity.getClassName());
                });
            }
            studentDTO.setClassEntityName(classNames);
            studentDTOS.add(studentDTO);
        });

        return ResponseEntity.ok(studentDTOS);

    }
    @GetMapping("getById/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            return new ResponseEntity<>("Không tìm thấy sinh viên có ID: " + id, HttpStatus.BAD_REQUEST);
        }
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.get().getId());
        studentDTO.setFullName(student.get().getFullName());

        List<ClassEntity> classEntities = student.get().getClassEntities();
        List<String> classNames = new ArrayList<>();

        if (classEntities != null) {
            classEntities.forEach(classEntity -> {
                classNames.add(classEntity.getClassName());
            });
        }
        studentDTO.setClassEntityName(classNames);

        return ResponseEntity.ok(studentDTO);

    }
}
