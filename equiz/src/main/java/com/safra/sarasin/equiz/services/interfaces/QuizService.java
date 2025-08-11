package com.safra.sarasin.equiz.services.interfaces;

import com.safra.sarasin.equiz.payload.request.CreateQuizDTO;
import com.safra.sarasin.equiz.payload.request.QuestionDTO;
import com.safra.sarasin.equiz.payload.response.ApiResponse;
import com.safra.sarasin.equiz.payload.response.QuestionResponse;
import com.safra.sarasin.equiz.payload.response.ResultResponse;

import java.util.List;


public interface QuizService {
    void addQuestions(List<QuestionDTO> questionDTOS, Long quizId);

    List<QuestionResponse> getAllQuestions();

    QuestionResponse findQuestionsById(Long questionId);

    ApiResponse saveUserResponse(Long questionId, Long userResponse, String email);

    Long createQuiz(CreateQuizDTO createQuizDTO); //, Long userId

    ResultResponse getUserResponseSummary(String email);
}
