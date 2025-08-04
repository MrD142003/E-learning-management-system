package vn.com.elearning.controller;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.PagingDTO;
import vn.com.elearning.dto.SubjectCreateDTO;
import vn.com.elearning.dto.SubjectDTO;
import vn.com.elearning.dto.SubjectUpdateDTO;
import vn.com.elearning.entity.Subject;
import vn.com.elearning.service.StudentService;
import vn.com.elearning.service.SubjectService;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class SubjectController {

    SubjectService subjectService;
    StudentService studentService;
    ModelMapper modelMapper;

    @GetMapping("/subject-list")
    public String getAll(Model model, Pageable pageable) {
        log.info("Get All Subjects");
        Page<SubjectDTO> pSubject = subjectService.getAll(pageable);
        PagingDTO<SubjectDTO> result = new PagingDTO<>();
        result.setListDTO(pSubject.getContent());

        result.setPage(pSubject.getNumber());
        result.setTotalPage(pSubject.getTotalPages());

        result.setSize(pSubject.getSize());
        result.setNumElement(pSubject.getNumberOfElements());
        result.setTotalElement(pSubject.getTotalElements());

        result.setFirst(pSubject.isFirst());
        result.setLast(pSubject.isLast());

        model.addAttribute("subject", result);
        log.info("Return All subjects");
        return "SubjectList";
    }

    @GetMapping("/subject-by-subject-name")
    public String getByFullName(@RequestParam(required = false, defaultValue = "") String subjectName,
                                Pageable pageable,
                                Model model) {
        log.info("Search subject by subject name = '{}'", subjectName);

        Page<SubjectDTO> pSubject = subjectService.findBySubjectName(subjectName, pageable);
        PagingDTO<SubjectDTO> result = new PagingDTO<>();
        result.setListDTO(pSubject.getContent());

        result.setPage(pSubject.getNumber());
        result.setTotalPage(pSubject.getTotalPages());

        result.setSize(pSubject.getSize());
        result.setNumElement(pSubject.getNumberOfElements());
        result.setTotalElement(pSubject.getTotalElements());

        result.setFirst(pSubject.isFirst());
        result.setLast(pSubject.isLast());

        model.addAttribute("subject", result);
        model.addAttribute("searchKeyword", subjectName);

        if (pSubject.isEmpty()) {
            log.info("Subject Name not found");
            model.addAttribute("notFoundName", "Không tìm thấy môn học nào có tên: " + subjectName);
        }
        log.info("Return subject by subject name = '{}'", subjectName);
        return "SubjectList";
    }

    @GetMapping("/subject-create")
    public String showCreateForm(Model model) {
        model.addAttribute("subjectCreateDTO", new SubjectCreateDTO());
        model.addAttribute("students", studentService.findAll());
        return "SubjectCreate";
    }

    @PostMapping("/subject-create")
    public String createSubject(@Valid SubjectCreateDTO subjectCreateDTO,
                                BindingResult result,
                                Model model) {
        log.info("Create subject with id: '{}'", subjectCreateDTO.getId());

        if (result.hasErrors()) {
            model.addAttribute("studentCreateDTO", subjectCreateDTO);
            model.addAttribute("students", studentService.findAll());
            return "SubjectCreate";
        }

        subjectService.create(subjectCreateDTO);
        log.info("Subject with id: '{}' has been created", subjectCreateDTO.getId());
        return "redirect:/subject-list";
    }

    @GetMapping("/subject-edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        log.info("Show subject with id: '{}'", id);
        Optional<Subject> subjectOptional = subjectService.findById(id);
        if (subjectOptional.isEmpty()) {
            log.warn("Subject not found with ID {}", id);
            return "redirect:/subject-list";
        }

        Subject subject = subjectOptional.get();
        SubjectUpdateDTO subjectUpdateDTO = modelMapper.map(subject, SubjectUpdateDTO.class);

        if (subject.getStudents() != null) {
            List<Integer> studentIds = subject.getStudents().stream()
                    .map(student -> student.getId())
                    .toList();
            subjectUpdateDTO.setStudentIds(studentIds);
        }

        model.addAttribute("subjectUpdateDTO", subjectUpdateDTO);
        model.addAttribute("students", studentService.findAll());
        log.info("Return form subject with id: '{}'", id);
        return "SubjectEdit";
    }


    @PostMapping("/subject-edit/{id}")
    public String editStudent(@PathVariable int id, @Valid SubjectUpdateDTO subjectUpdateDTO,
                              BindingResult result,
                              Model model) {
        log.info("Edit subject with id: '{}'", id);
        if (subjectService.existsBySubjectNameAndIdNot(subjectUpdateDTO.getSubjectName(), subjectUpdateDTO.getId())) {
            result.rejectValue("subjectName", "error.subjectName", "Tên môn học đã tồn tại trong hệ thống");
        }
        if (result.hasErrors()) {
            model.addAttribute("subjectUpdateDTO", subjectUpdateDTO);
            model.addAttribute("students", studentService.findAll());
            return "SubjectEdit";
        }

        subjectService.update(subjectUpdateDTO);
        log.info("Subject with id: '{}' has been updated", id);
        return "redirect:/subject-list";
    }

    @GetMapping("subject-delete/{id}")
    public String delete(@PathVariable int id) {
        log.info("Delete subject with id: '{}'", id);
        Optional<Subject> optionalSubject = subjectService.findById(id);
        if (optionalSubject.isEmpty()) {
            return "redirect:/subject-list";
        }

        subjectService.delete(optionalSubject.get());
        log.info("Subject with id: '{}' has been deleted", id);
        return "redirect:/subject-list";
    }


}
