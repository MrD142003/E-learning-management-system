package vn.com.elearning.controller;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.dto.LessonCreateDTO;
import vn.com.elearning.dto.LessonDTO;
import vn.com.elearning.dto.LessonUpdateDTO;
import vn.com.elearning.entity.Course;
import vn.com.elearning.entity.Lesson;
import vn.com.elearning.service.CourseService;
import vn.com.elearning.service.LessonService;

import java.util.Optional;

@RestController
@RequestMapping("/lessons")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LessonController {

    LessonService lessonService;

    CourseService courseService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getData(@PathVariable int id) {
        Optional<Lesson> oplLesson = lessonService.getLessonById(id);
        if (oplLesson.isEmpty()) {
            return new ResponseEntity<>("Lesson is not found !", HttpStatus.BAD_REQUEST);
        }

        Lesson lesson = oplLesson.get();
        LessonDTO lessonDTO = new LessonDTO();
        lessonDTO.setId(lesson.getId());
        lessonDTO.setLessonName(lesson.getLessonName());
        lessonDTO.setTime(lesson.getTime());
        lessonDTO.setDescription(lesson.getDescription());

        Course course = lesson.getCourse();
        if (course != null) {
            lessonDTO.setCourse(course.getName());
        }
        return ResponseEntity.ok(lessonDTO);
    }

    @PostMapping("add-to-course")
    public ResponseEntity<?> create(@Valid @RequestBody LessonCreateDTO lessonCreateDTO){
        Optional<Lesson> opLesson = lessonService.getLessonByCourse(lessonCreateDTO.getLessonName());
        // check course đã tồn tại
        if(opLesson.isPresent()){
            return new ResponseEntity<>("Course already existed !", HttpStatus.BAD_REQUEST);
        }

        Lesson lesson = new Lesson();
        lesson.setLessonName(lessonCreateDTO.getLessonName());
        lesson.setTime(lessonCreateDTO.getTime());
        lesson.setDescription(lessonCreateDTO.getDescription());

        Course course = new Course();
        course.setId(lessonCreateDTO.getCourseId());

        // Kiểm tra courseId có được truyền không
        if (lessonCreateDTO.getCourseId() != null) {
            Optional<Course> opCourse = courseService.getCourseById(lessonCreateDTO.getCourseId());
            if (opCourse.isEmpty()) {
                return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
            }
            lesson.setCourse(course);
        } else {
            lesson.setCourse(null); // không gán khóa học nào
        }

        lessonService.save(lesson);

        return new ResponseEntity<>("Create lesson success !", HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable int id,
                                    @Valid @RequestBody LessonUpdateDTO lessonUpdateDTO){
        Optional<Lesson> opLesson = lessonService.getLessonById(id);
        if(opLesson.isEmpty()){
            return new ResponseEntity<>("Id not existed! id = " + id, HttpStatus.BAD_REQUEST);
        }

        Lesson lesson = opLesson.get();
        lesson.setLessonName(lessonUpdateDTO.getLessonName());
        lesson.setTime(lessonUpdateDTO.getTime());
        lesson.setDescription(lessonUpdateDTO.getDescription());

        Course course = new Course();
        course.setId(lessonUpdateDTO.getCourseId());
        lesson.setCourse(course);
        lessonService.update(lesson);

        return new ResponseEntity<>("Update lesson success !", HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        Optional<Lesson> opLesson = lessonService.getLessonById(id);
        if(opLesson.isEmpty()){
            return new ResponseEntity<>("Id not existed! id = " + id, HttpStatus.BAD_REQUEST);
        }

        Lesson lesson = opLesson.get();

        lessonService.delete(lesson);

        return new ResponseEntity<>("Delete lesson success !", HttpStatus.OK);
    }
}
