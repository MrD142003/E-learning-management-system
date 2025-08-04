package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Lesson;
import vn.com.elearning.repository.LessonRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LessonService {

    LessonRepository lessonRepo;

    public Optional<Lesson> getLessonById(int lessonId) {
        return lessonRepo.findById(lessonId);
    }

    public boolean save(Lesson lesson) {
        lessonRepo.save(lesson);
        return true;
    }

    public Optional<Lesson> getLessonByCourse(String lessonName){
        Optional<Lesson> opLesson = lessonRepo.getLessonByName(lessonName);
        return opLesson;
    }

    public List<Lesson> getLessonsByCourseId(int courseId) {
        return lessonRepo.findByCourseId(courseId);
    }

    public boolean update(Lesson lesson){
        lessonRepo.save(lesson);
        return true;
    }

    public boolean delete(Lesson lesson){
        lessonRepo.delete(lesson);
        return true;
    }
}
