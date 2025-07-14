package vn.com.elearning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.com.elearning.entity.Lessons;
import vn.com.elearning.service.LessonService;

import java.util.Optional;

@RestController
@RequestMapping("/lessons")
public class LessonController {
    @Autowired
    private LessonService lessonService;

    @GetMapping("/{lessonsId}")
    public Lessons getData(@PathVariable int lessonsId) {
        Optional<Lessons> oplLesson = lessonService.getLessonById(lessonsId);
        if (oplLesson.isEmpty()) {
            return null;
        }
        return oplLesson.get();
    }
}
