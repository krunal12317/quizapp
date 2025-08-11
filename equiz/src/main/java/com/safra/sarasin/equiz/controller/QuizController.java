package com.safra.sarasin.equiz.controller;

import com.safra.sarasin.equiz.payload.response.ApiResponse;
import com.safra.sarasin.equiz.payload.response.QuestionResponse;
import com.safra.sarasin.equiz.payload.response.ResultResponse;
import com.safra.sarasin.equiz.services.QuizServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class QuizController {

    private final QuizServiceImpl quizService;

    @Tag(name = "EQuiz APIs", description = "APIs for managing Quiz")
    @Operation(summary = "Fetch All Question", description = "API to fetch All question and options to select")
    @GetMapping("/question/all")
    public ResponseEntity<List<QuestionResponse>> getAllQuestions() {
        List<QuestionResponse> questionsList = quizService.getAllQuestions();
        return new ResponseEntity<>(questionsList, HttpStatus.OK);
    }

    @Tag(name = "EQuiz APIs", description = "APIs for managing Quiz")
    @Operation(summary = "Fetch By Question Id", description = "API to fetch question and options to select by question id")
    @GetMapping("/question/{questionId}")
    public ResponseEntity<QuestionResponse> findQuestionsById(@PathVariable Long questionId) {
        QuestionResponse question = quizService.findQuestionsById(questionId);
        return new ResponseEntity<>(question, HttpStatus.OK);
    }

    @Tag(name = "EQuiz APIs", description = "APIs for managing Quiz")
    @Operation(summary = "Save User Response", description = "API to save user response")
    @PostMapping("/question/{questionId}/response")
    public ResponseEntity<ApiResponse>  captureUserResponses(@PathVariable Long questionId, @RequestParam(name="userResponse") Long userResponse,
                                                        Principal principal){
        ApiResponse apiResponse = quizService.saveUserResponse(questionId,userResponse,principal.getName());
        return new ResponseEntity<>(apiResponse, apiResponse.getHttpStatus());
    }
    @Tag(name = "EQuiz APIs", description = "APIs for managing Quiz")
    @Operation(summary = "Get quiz summary", description = "API to fetch all user response")
    @GetMapping("/result/summary")
    public ResponseEntity<ResultResponse> getUserResponseSummary(Principal principal) {
        ResultResponse result = quizService.getUserResponseSummary(principal.getName());
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
