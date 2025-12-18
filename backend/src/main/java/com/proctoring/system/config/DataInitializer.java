package com.proctoring.system.config;

import com.proctoring.system.model.Exam;
import com.proctoring.system.model.Option;
import com.proctoring.system.model.Question;
import com.proctoring.system.repository.ExamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ExamRepository examRepository;

    @Override
    public void run(String... args) {
        // Create sample exam only if it doesn't exist
        if (examRepository.findByAccessCode("EXAM101").isEmpty()) {
            Exam exam = Exam.builder()
                    .title("Final Computer Science Exam")
                    .description("Standard proctoring test exam")
                    .accessCode("EXAM101")
                    .startTime(LocalDateTime.now().minusHours(1))
                    .endTime(LocalDateTime.now().plusHours(5))
                    .build();

            // Add sample questions
            Question q1 = Question.builder()
                    .text("What is the primary purpose of a Proctoring System?")
                    .exam(exam)
                    .build();
            q1.setOptions(Arrays.asList(
                    Option.builder().text("To facilitate cheating").correct(false).question(q1).build(),
                    Option.builder().text("To ensure exam integrity").correct(true).question(q1).build(),
                    Option.builder().text("To provide answers").correct(false).question(q1).build(),
                    Option.builder().text("To play games").correct(false).question(q1).build()
            ));

            Question q2 = Question.builder()
                    .text("Which technology is used for real-time face detection in this project?")
                    .exam(exam)
                    .build();
            q2.setOptions(Arrays.asList(
                    Option.builder().text("OpenCV Python").correct(false).question(q2).build(),
                    Option.builder().text("Face-API.js").correct(true).question(q2).build(),
                    Option.builder().text("Microsoft Word").correct(false).question(q2).build(),
                    Option.builder().text("TensorFlow Lite").correct(false).question(q2).build()
            ));

            exam.setQuestions(Arrays.asList(q1, q2));
            examRepository.save(exam);
            System.out.println(">>> Sample Exam 'EXAM101' created.");
        }
    }
}
