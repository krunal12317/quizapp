package com.safra.sarasin.equiz.payload.response;

import com.safra.sarasin.equiz.payload.request.OptionDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestionResponse {

    private Long questionId;

    private String question;

    private List<OptionDTO> optionDTOList;

}