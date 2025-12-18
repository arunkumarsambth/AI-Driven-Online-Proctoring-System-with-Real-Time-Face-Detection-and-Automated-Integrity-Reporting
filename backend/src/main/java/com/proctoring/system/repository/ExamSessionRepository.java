package com.proctoring.system.repository;

import com.proctoring.system.model.ExamSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamSessionRepository extends JpaRepository<ExamSession, Long> {
    List<ExamSession> findByExamId(Long examId);
    Optional<ExamSession> findByUserIdAndExamId(Long userId, Long examId);
}
