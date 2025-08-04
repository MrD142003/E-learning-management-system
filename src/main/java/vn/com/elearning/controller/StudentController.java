package vn.com.elearning.controller;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.PagingDTO;
import vn.com.elearning.dto.StudentCreateDTO;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.dto.StudentUpdateDTO;
import vn.com.elearning.entity.Student;
import vn.com.elearning.service.StudentService;
import vn.com.elearning.service.SubjectService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class StudentController {

    StudentService studentService;
    SubjectService subjectService;
    ModelMapper modelMapper;

    @GetMapping("student-list")
    public String getAll(Model model, Pageable pageable) {
        log.info("Get All Students");
        Page<StudentDTO> pStudent = studentService.getAll(pageable);
        PagingDTO<StudentDTO> result = new PagingDTO<>();
        result.setListDTO(pStudent.getContent());

        result.setPage(pStudent.getNumber());
        result.setTotalPage(pStudent.getTotalPages());

        result.setSize(pStudent.getSize());
        result.setNumElement(pStudent.getNumberOfElements());
        result.setTotalElement(pStudent.getTotalElements());

        result.setFirst(pStudent.isFirst());
        result.setLast(pStudent.isLast());

        model.addAttribute("student", result);
        log.info("Return All students");
        return "StudentList";
    }

    @GetMapping("/student-by-name")
    public String getByFullName(@RequestParam(required = false, defaultValue = "") String fullName,
                                Pageable pageable,
                                Model model) {
        log.info("Search students by full name = '{}'", fullName);

        Page<StudentDTO> pStudent = studentService.findByFullName(fullName, pageable);
        PagingDTO<StudentDTO> result = new PagingDTO<>();
        result.setListDTO(pStudent.getContent());

        result.setPage(pStudent.getNumber());
        result.setTotalPage(pStudent.getTotalPages());

        result.setSize(pStudent.getSize());
        result.setNumElement(pStudent.getNumberOfElements());
        result.setTotalElement(pStudent.getTotalElements());

        result.setFirst(pStudent.isFirst());
        result.setLast(pStudent.isLast());

        model.addAttribute("student", result);
        model.addAttribute("searchKeyword", fullName); // để hiển thị lại từ khoá tìm kiếm nếu cần

        if (pStudent.isEmpty()) {
            log.info("FullName not found");
            model.addAttribute("notFoundName", "Không tìm thấy sinh viên nào có tên: " + fullName);
        }
        log.info("Return student by full name = '{}'", fullName);
        return "StudentList";
    }

    @GetMapping("/student-by-id/{id}")
    public String getByIdStudent(@PathVariable Integer id, Model model) {
        Optional<StudentDTO> studentOptional = studentService.findByIdStudent(id);

        PagingDTO<StudentDTO> result = new PagingDTO<>();

        if (studentOptional.isEmpty()) {
            log.info("ID Student not found");
            model.addAttribute("notFoundId", "Không tìm thấy sinh viên với ID = " + id);

            // Gán giá trị rỗng để tránh lỗi Thymeleaf
            result.setListDTO(new ArrayList<>());
            result.setPage(0);
            result.setTotalPage(1);
            result.setSize(1);
            result.setNumElement(0);
            result.setTotalElement(0);
            result.setFirst(true);
            result.setLast(true);

            model.addAttribute("student", result);
            log.info("Return empty list");
            return "StudentList";
        }

        // Nếu tìm thấy sinh viên
        StudentDTO studentDTO = studentOptional.get();
        List<StudentDTO> singleList = new ArrayList<>();
        singleList.add(studentDTO);
        result.setListDTO(singleList);
        result.setPage(0);
        result.setTotalPage(1);
        result.setSize(1);
        result.setNumElement(1);
        result.setTotalElement(1);
        result.setFirst(true);
        result.setLast(true);

        model.addAttribute("student", result);
        log.info("Return student by Id = '{}'", id);
        return "StudentList";
    }

    @GetMapping("/student-create")
    public String showCreateForm(Model model) {
        model.addAttribute("studentCreateDTO", new StudentCreateDTO());
        model.addAttribute("subjects", subjectService.findAll());
        return "StudentCreate";
    }

    @PostMapping("/student-create")
    public String createStudent(@Valid StudentCreateDTO studentCreateDTO,
                                BindingResult result,
                                Model model) {
        log.info("Create student with id: '{}'", studentCreateDTO.getId());
        if (studentService.existsByEmail(studentCreateDTO.getEmail())) {
            result.rejectValue("email", "error.email", "Email đã tồn tại trong hệ thống");
        }

        if (studentService.existsByUsername(studentCreateDTO.getUsername())) {
            result.rejectValue("username", "error.username", "Username đã tồn tại trong hệ thống");
        }

        if (result.hasErrors()) {
            model.addAttribute("studentCreateDTO", studentCreateDTO);
            model.addAttribute("subjects", subjectService.findAll());
            return "StudentCreate";
        }

        studentService.create(studentCreateDTO);
        log.info("Student with id: '{}' has been created", studentCreateDTO.getId());
        return "redirect:/student-list";
    }

    @GetMapping("/student-edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        log.info("Show student with id: '{}'", id);
        Optional<Student> studentOptional = studentService.findById(id);
        if (studentOptional.isEmpty()) {
            log.warn("Student not found with ID {}", id);
            return "redirect:/student-list";
        }

        Student student = studentOptional.get();
        StudentUpdateDTO studentUpdateDTO = modelMapper.map(student, StudentUpdateDTO.class);

        if (student.getSubjects() != null) {
            List<Integer> subjectIds = student.getSubjects().stream()
                    .map(subject -> subject.getId())
                    .toList();
            studentUpdateDTO.setSubjectIds(subjectIds);
        }

        model.addAttribute("studentUpdateDTO", studentUpdateDTO);
        model.addAttribute("subjects", subjectService.findAll());
        log.info("Return form student with id: '{}'", id);
        return "StudentEdit";
    }


    @PostMapping("/student-edit/{id}")
    public String editStudent(@PathVariable int id, @Valid StudentUpdateDTO studentUpdateDTO,
                                BindingResult result,
                                Model model) {
        log.info("Edit student with id: '{}'", id);
        if (studentService.existsByEmailAndIdNot(studentUpdateDTO.getEmail(), id)) {
            result.rejectValue("email", "error.email", "Email đã tồn tại trong hệ thống");
        }

        if (studentService.existsByUsernameAndIdNot(studentUpdateDTO.getUsername(), id)) {
            result.rejectValue("username", "error.username", "Username đã tồn tại trong hệ thống");
        }

        if (result.hasErrors()) {
            model.addAttribute("studentUpdateDTO", studentUpdateDTO);
            model.addAttribute("subjects", subjectService.findAll());
            return "StudentEdit";
        }

        studentService.update(studentUpdateDTO);
        log.info("Student with id: '{}' has been updated", id);
        return "redirect:/student-list";
    }


    @GetMapping("student-delete/{id}")
    public String delete(@PathVariable int id) {
        log.info("Delete student with id: '{}'", id);
        Optional<Student> optionalStudent = studentService.findById(id);
        if (optionalStudent.isEmpty()) {
            return "redirect:/student-list";
        }

        studentService.delete(optionalStudent.get());
        log.info("Student with id: '{}' has been deleted", id);
        return "redirect:/student-list";
    }


}
