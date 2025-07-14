package vn.com.elearning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Lessons;
import vn.com.elearning.repository.LessonRepository;

import java.util.Optional;

@Service
public class LessonService {
    @Autowired
    private LessonRepository lessonRepo;

    public Optional<Lessons> getLessonById(int lessonId) {
        return lessonRepo.findById(lessonId);
    }
}
