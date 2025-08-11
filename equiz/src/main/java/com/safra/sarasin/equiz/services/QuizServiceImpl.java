package com.safra.sarasin.equiz.services;

import com.safra.sarasin.equiz.entities.*;
import com.safra.sarasin.equiz.payload.request.CreateQuizDTO;
import com.safra.sarasin.equiz.payload.request.OptionDTO;
import com.safra.sarasin.equiz.payload.request.QuestionDTO;
import com.safra.sarasin.equiz.payload.response.ApiResponse;
import com.safra.sarasin.equiz.payload.response.QuestionResponse;
import com.safra.sarasin.equiz.payload.response.ResultResponse;
import com.safra.sarasin.equiz.repositories.QuestionRepository;
import com.safra.sarasin.equiz.repositories.QuizRepository;
import com.safra.sarasin.equiz.repositories.UserRepository;
import com.safra.sarasin.equiz.repositories.UserResponseRepository;
import com.safra.sarasin.equiz.services.interfaces.QuizService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements QuizService {

    private final ModelMapper modelMapper;

    private final QuizRepository quizRepository;

    private final QuestionRepository questionRepository;

    private final UserResponseRepository userResponseRepository;

    private final UserRepository userRepository;

    @Override
    public Long createQuiz(CreateQuizDTO createQuizDTO) { //, Long userId
        //User user = userRepository.findById(userId).get();
        Quizzes quiz = modelMapper.map(createQuizDTO, Quizzes.class);
        quiz.setActive(true);
        Quizzes saveQuiz = quizRepository.saveAndFlush(quiz);
        return saveQuiz.getQuizId();
    }

   @Override
    public void addQuestions(List<QuestionDTO> questionDTOS, Long quizId) {
        Quizzes quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new EntityNotFoundException("Quiz not found with ID: " + quizId));
        List<Questions> questionsList = questionDTOS.stream()
                .map(questionDTO -> {
                    Questions question = modelMapper.map(questionDTO, Questions.class);
                    question.setQuiz(quiz);
                    List<Options> options = questionDTO.getOptions().stream()
                            .map(optionText -> {
                                Options option = new Options();
                                option.setText(optionText.getText());
                                option.setNextquestionid(optionText.getNextquestionid());
                                option.setQuestions(question);
                                return option;
                            })
                            .collect(Collectors.toList());
                    question.setOptions(options);
                    return question;
                })
                .collect(Collectors.toList());
        questionRepository.saveAllAndFlush(questionsList);
   }

    @Override
    public List<QuestionResponse> getAllQuestions() {
        Quizzes quiz = quizRepository.findByActive(true);
       List<Questions> questionsList = questionRepository.findByQuiz(quiz);

        if (questionsList == null || questionsList.isEmpty()) {
            throw new EntityNotFoundException("No questions found for quiz ID: " + quiz.getQuizId());
        }
       List<QuestionResponse> questionResponseList = questionsList.stream().map(q -> {
           QuestionResponse questionResponse = modelMapper.map(q, QuestionResponse.class);
           List<OptionDTO> optionDTOList = q.getOptions().stream().map( option -> {
               OptionDTO optionDTO = modelMapper.map(option, OptionDTO.class);
              return  optionDTO;
           }).collect(Collectors.toList());
           questionResponse.setOptionDTOList(optionDTOList);
           return questionResponse;
       }).collect(Collectors.toList());

    return questionResponseList;
    }

    @Override
    public QuestionResponse findQuestionsById(Long questionId) {
        Questions question = questionRepository.findById(questionId).
                orElseThrow(() -> new EntityNotFoundException("Question not found with question id : " + questionId));

            QuestionResponse questionResponse = modelMapper.map(question, QuestionResponse.class);
            List<OptionDTO> optionDTOList = question.getOptions().stream().map( option -> {
                OptionDTO optionDTO = modelMapper.map(option, OptionDTO.class);
                return  optionDTO;
            }).collect(Collectors.toList());
            questionResponse.setOptionDTOList(optionDTOList);
            return questionResponse;

   }


    @Override
    public ApiResponse saveUserResponse(Long questionId, Long userResponse, String email) {
        Users user = userRepository.findByEmail(email).
                orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        Questions question = questionRepository.findById(questionId).
                orElseThrow(() -> new EntityNotFoundException("Question not found with question id : " + questionId));
        Responses responses = new Responses();
        responses.setQuestion(question);
        responses.setQuiz(question.getQuiz());
        responses.setUser(user);
        question.getOptions().stream()
                .filter(t -> t.getOptionId().equals(userResponse)).findFirst()
                .ifPresent(o -> responses.setOption(o));
        Responses savedResponse = userResponseRepository.saveAndFlush(responses);
        ApiResponse apiResponse = new ApiResponse();
        if(ObjectUtils.isEmpty(savedResponse)){
            apiResponse.setMessage("Failure");
            apiResponse.setHttpStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        } else {
            apiResponse.setMessage("Success");
            apiResponse.setHttpStatus(HttpStatus.OK);
        }
        return apiResponse;
    }

    @Override
    public ResultResponse getUserResponseSummary(String email) {
        Users user = userRepository.findByEmail(email).
                orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        Quizzes quiz = quizRepository.findByActive(true);

        List<Responses> responsesList = userResponseRepository.findByUserAndQuiz(user, quiz);
        if (responsesList == null || responsesList.isEmpty()) {
            throw new EntityNotFoundException("No responses result found for user: "+user.getUserId() +" and quiz: " + quiz.getQuizId());
        }
        ResultResponse resultResponse = new ResultResponse();
        resultResponse.setUserName(user.getUserName());
        resultResponse.setEmail(user.getEmail());
        resultResponse.setCreateQuizDTO(modelMapper.map(quiz, CreateQuizDTO.class));

        List<QuestionResponse> questionResponseList = responsesList.stream().map(response -> {
            QuestionResponse questionResponse = modelMapper.map(response.getQuestion(), QuestionResponse.class);
            questionResponse.setOptionDTOList(Arrays.asList(modelMapper.map(response.getOption(), OptionDTO.class)));
            return questionResponse;
        }).toList();
        resultResponse.setQuestionResponse(questionResponseList);
        return resultResponse;
    }
}
