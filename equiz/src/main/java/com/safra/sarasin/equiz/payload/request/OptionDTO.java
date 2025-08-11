package com.safra.sarasin.equiz.payload.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OptionDTO {

    public OptionDTO(String text, Integer nextquestionid) {
        this.text = text;
        this.nextquestionid = nextquestionid;
    }

    private Long optionId;
    private String text;

    private Integer nextquestionid;
}
