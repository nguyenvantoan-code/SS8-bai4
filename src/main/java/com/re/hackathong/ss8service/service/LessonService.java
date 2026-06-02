package com.re.hackathong.ss8service.service;

import com.re.hackathong.ss8service.entity.LessonVideo;
import com.re.hackathong.ss8service.exception.AccessDeniedException;
import com.re.hackathong.ss8service.exception.ResourceNotFoundException;
import com.re.hackathong.ss8service.repository.LessonVideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonVideoRepository lessonRepository;

    public String watchLesson(
            Long lessonId,
            String username) {

        LessonVideo lesson =
                lessonRepository.findById(lessonId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Lesson video not found"));

        if(!lesson.getIsFree()) {

            boolean purchased =
                    checkPurchasedCourse(
                            username,
                            lesson.getCourseId());

            if(!purchased) {
                throw new AccessDeniedException(
                        "You have not purchased this course yet.");
            }
        }

        return lesson.getVideoUrl();
    }

    private boolean checkPurchasedCourse(
            String username,
            Long courseId) {

        return false; // giả lập
    }
}