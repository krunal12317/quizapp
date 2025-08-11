package com.safra.sarasin.equiz.payload.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateQuizDTO {

    @Schema(description = "Providing quiz name to be created")
    private String quizName;

    @Schema(description = "Total number of question in the quiz")
    private Integer totalQuestions;

}
