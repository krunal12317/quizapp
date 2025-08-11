package com.safra.sarasin.equiz.payload.response;

import com.safra.sarasin.equiz.payload.request.CreateQuizDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResultResponse {

    private String email;

    private String userName;

    private CreateQuizDTO createQuizDTO;

    private List<QuestionResponse> questionResponse = new ArrayList<>();

    //private OptionDTO answerResponse;



}