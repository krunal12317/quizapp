package com.safra.sarasin.equiz.repositories;

import com.safra.sarasin.equiz.entities.Quizzes;
import com.safra.sarasin.equiz.entities.Responses;
import com.safra.sarasin.equiz.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface UserResponseRepository extends JpaRepository<Responses, Long> {
    List<Responses> findByUserAndQuiz(Users user, Quizzes quiz);

}