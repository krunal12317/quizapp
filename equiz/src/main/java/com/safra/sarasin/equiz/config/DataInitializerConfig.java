package com.safra.sarasin.equiz.config;

import com.safra.sarasin.equiz.payload.request.CreateUserDTO;
import com.safra.sarasin.equiz.payload.request.CreateQuizDTO;
import com.safra.sarasin.equiz.payload.request.OptionDTO;
import com.safra.sarasin.equiz.payload.request.QuestionDTO;
import com.safra.sarasin.equiz.services.QuizServiceImpl;
import com.safra.sarasin.equiz.services.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializerConfig implements CommandLineRunner {
    
    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private QuizServiceImpl quizService;

    @Autowired
    private QuizServiceImpl questionService;
    
    @Override
    public void run(String... args) throws Exception {
        try {
            System.out.println("Creating User");
            userService.createUser(new CreateUserDTO("Dummy User", "dummyuser@gmail.com", "password@123"));
            System.out.println("Sample users created");

            System.out.println("Creating Quiz");
            Long quizId = quizService.createQuiz(new CreateQuizDTO("Employee feedback", 7));
            System.out.println("Quiz Created");

            System.out.println("Creating Question set");
            questionService.addQuestions(prepareQuestionAndOptionList(), quizId);
            System.out.println("Question set Created");

        } catch (Exception e) {
            System.out.println("Users might already exist: " + e.getMessage());
        }
    }

    public List<QuestionDTO> prepareQuestionAndOptionList() {
        List<QuestionDTO> questionDTOList = new ArrayList<>();

        questionDTOList.add(new QuestionDTO("How satisfied are you with your current work-life balance?",
                Arrays.asList(new OptionDTO("Very satisfied",2),
                        new OptionDTO("Satisfied",2),
                        new OptionDTO("Neutral",5),
                                new OptionDTO("Dissatisfied",5),
                                        new OptionDTO("Very dissatisfied",5))));

        questionDTOList.add(new QuestionDTO("Do you prefer working from home or in the office?",
                Arrays.asList(new OptionDTO("Home",3),new OptionDTO("Office",3),
                        new OptionDTO("Neutral",3), new OptionDTO("Hybrid",3))));

        questionDTOList.add(new QuestionDTO("What's your preferred beverage during work?",
                Arrays.asList(new OptionDTO("Coffee",7),new OptionDTO("Tea",7),new OptionDTO("Water",4), new OptionDTO("Energy drinks",4))));

        questionDTOList.add(new QuestionDTO("How would you rate team communication?",
                Arrays.asList(new OptionDTO("Excellent",0),new OptionDTO("Good",0),new OptionDTO("Average",0), new OptionDTO("Poor",0))));

        questionDTOList.add(new QuestionDTO("What is the primary factor affecting work-life balance?",
                Arrays.asList(new OptionDTO("Salary Level",2),new OptionDTO("Office Location",2),new OptionDTO("Job Title",2), new OptionDTO("Not Sure",6))));

        questionDTOList.add(new QuestionDTO("What is one effective strategy to improve work-life balance ?",
                Arrays.asList(new OptionDTO("Setting boundaries between work and personal time",2),new OptionDTO("Taking fewer breaks during work hours",2))));

        questionDTOList.add(new QuestionDTO("Do you prefer with milk and sugar?",
                Arrays.asList(new OptionDTO("Milk and Sugar",4),new OptionDTO("Only Milk",4),new OptionDTO("Only Sugar",4),new OptionDTO("No Milk or Sugar",4))));

        return questionDTOList;
    }

}