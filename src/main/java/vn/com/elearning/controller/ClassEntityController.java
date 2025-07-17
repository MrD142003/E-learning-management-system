package vn.com.elearning.controller;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.ClassEntityDTO;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.ClassEntity;
import vn.com.elearning.entity.Student;
import vn.com.elearning.service.ClassEntityService;
import vn.com.elearning.service.StudentService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("classentities")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ClassEntityController {

    @Autowired
    ClassEntityService classEntityService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<ClassEntity> classEntities = classEntityService.getAll();
        List<ClassEntityDTO> classEntityDTOS = new ArrayList<>();
       classEntities.forEach(classEntity -> {
            ClassEntityDTO classEntityDTO = new ClassEntityDTO();
            classEntityDTO.setId(classEntity.getId());
            classEntityDTO.setClassName(classEntity.getClassName());

           List<Student> students = classEntity.getStudents();
           List<String> fullNameStudents = new ArrayList<>();
           if (students != null) {
               students.forEach(student -> {
                   fullNameStudents.add(student.getFullName());
               });
           }
           classEntityDTO.setFullNameStudent(fullNameStudents);

           classEntityDTOS.add(classEntityDTO);
       });
        return ResponseEntity.ok(classEntityDTOS);
    }
    @GetMapping("getByClassName")
    public ResponseEntity<?> getByClassName(@RequestParam(required = false, defaultValue = "") String className) {
        List<ClassEntity> classEntities = classEntityService.getByClassName(className);
        if (classEntities.isEmpty()) {
            return new ResponseEntity<>("Không tìm thấy lớp học có tên: " + className, HttpStatus.BAD_REQUEST);
        }
        List<ClassEntityDTO> classEntityDTOS = new ArrayList<>();
        classEntities.forEach(classEntity -> {
            ClassEntityDTO classEntityDTO = new ClassEntityDTO();
            classEntityDTO.setId(classEntity.getId());
            classEntityDTO.setClassName(classEntity.getClassName());

            List<Student> students = classEntity.getStudents();
            List<String> fullNameStudents = new ArrayList<>();
            if (students != null) {
                students.forEach(student -> {
                    fullNameStudents.add(student.getFullName());
                });
            }
            classEntityDTO.setFullNameStudent(fullNameStudents);

            classEntityDTOS.add(classEntityDTO);
        });
        return ResponseEntity.ok(classEntityDTOS);

    }
    @GetMapping("getById/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        Optional<ClassEntity> classEntity = classEntityService.findById(id);
        if (classEntity.isEmpty()) {
            return new ResponseEntity<>("Không tìm thấy lớp hc có ID: " + id, HttpStatus.BAD_REQUEST);
        }
        ClassEntityDTO classEntityDTO = new ClassEntityDTO();
        classEntityDTO.setId(classEntity.get().getId());
        classEntityDTO.setClassName(classEntity.get().getClassName());

        List<Student> students = classEntity.get().getStudents();
        List<String> fullNames = new ArrayList<>();

        if (students != null) {
            students.forEach(student -> {
                fullNames.add(student.getFullName());
            });
        }
        classEntityDTO.setFullNameStudent(fullNames);

        return ResponseEntity.ok(classEntityDTO);
    }
}
