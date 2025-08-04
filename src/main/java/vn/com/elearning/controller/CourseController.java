package vn.com.elearning.controller;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import vn.com.elearning.dto.CourseDTO;
import vn.com.elearning.dto.PagingDTO;
import vn.com.elearning.entity.Course;
import vn.com.elearning.repository.CourseRepository;
import vn.com.elearning.service.CourseService;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CourseController {

    CourseService courseService;

    CourseRepository courseRepo;

    @GetMapping("paging")
    public ResponseEntity<?> getData(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> pCourse = courseRepo.findAll(pageable);
        // Tự map sang DTO
        List<CourseDTO> dtoList = pCourse.getContent()
                .stream()
                .map(this::convertToDTO)
                .toList();
        PagingDTO<CourseDTO> result = new PagingDTO<>();
        result.setListDTO(dtoList);
        result.setPage(pCourse.getNumber());
        result.setTotalPage(pCourse.getTotalPages());
        result.setSize(pCourse.getSize());
        result.setNumElement(pCourse.getNumberOfElements());
        result.setTotalElement(pCourse.getTotalElements());
        result.setFirst(pCourse.isFirst());
        result.setLast(pCourse.isLast());
        return ResponseEntity.ok(result);
    }

    @GetMapping("course-list")
    public String findAll(@RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "10") int size,
                          Model model){
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> coursePage = courseRepo.findAll(pageable);
        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        return "CourseList";
    }

    @GetMapping("course-add")
    public String add(){
        return "CourseAdd";
    }

    @PostMapping("course-save")
    public String save(@RequestParam String name,
                       @RequestParam int time){

        Course course = new Course();
        course.setName(name);
        course.setTime(time);
        courseService.save(course);

        return "redirect:/course-list";
    }

    @GetMapping("course-edit/{id}")
    public String edit(@PathVariable int id,
                       Model model){
        // hiển thị lại dữ liệu để sửa
        Course course = courseService.getCourseById(id).get();
        model.addAttribute("course", course);
        return "CourseEdit";
    }

    @PostMapping("course-update/{id}")
    public String update(@PathVariable int id,
                         @RequestParam String name,
                         @RequestParam int time){

        Course course = courseService.getCourseById(id).get();
        course.setName(name);
        course.setTime(time);

        courseService.save(course);

        return "redirect:/course-list";
    }

    @GetMapping("course-delete/{id}")
    public String deleteCourse(@PathVariable int id){
        Optional<Course> opCourse = courseService.getCourseById(id);
        if(opCourse.isEmpty()){
            return "redirect:/course-list";
        }
        // xóa và trả về
        courseService.delete(opCourse.get());
        return "redirect:/course-list";
    }

    private CourseDTO convertToDTO(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setTime(course.getTime());
        return dto;
    }
}
