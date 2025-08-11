package com.safra.sarasin.equiz.repositories;

import com.safra.sarasin.equiz.entities.Questions;
import com.safra.sarasin.equiz.entities.Quizzes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Questions, Long> {
    List<Questions> findByQuiz(Quizzes quiz);
}

