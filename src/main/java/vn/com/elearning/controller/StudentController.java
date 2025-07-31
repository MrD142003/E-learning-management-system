package vn.com.elearning.controller;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.PagingDTO;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.service.StudentService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class StudentController {

    StudentService studentService;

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



}
