package com.safra.sarasin.equiz.repositories;


import com.safra.sarasin.equiz.entities.Quizzes;
import org.springframework.data.jpa.repository.JpaRepository;


public interface QuizRepository extends JpaRepository<Quizzes, Long> {
    Quizzes findByActive(boolean active);
}
