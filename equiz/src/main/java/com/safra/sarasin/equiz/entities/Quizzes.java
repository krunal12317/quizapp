package com.safra.sarasin.equiz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "Quizzes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Quizzes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "quiz_id")
    private Long quizId;

    @Column(name = "quiz_name")
    private String quizName;

    @Column(name = "total_question")
    private Integer totalQuestions;

    @Column(name = "active")
    private boolean active;

}
