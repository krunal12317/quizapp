package com.safra.sarasin.equiz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Questions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Long questionId;

    @Column(name = "question")
    private String question;

    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quizzes quiz;

    @ToString.Exclude
    @OneToMany(mappedBy = "questions", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Options> options = new ArrayList<>();

}
