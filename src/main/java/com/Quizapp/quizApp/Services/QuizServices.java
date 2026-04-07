package com.Quizapp.quizApp.Services;

import com.Quizapp.quizApp.DTO.*;
import com.Quizapp.quizApp.Model.Quiz;
import com.Quizapp.quizApp.Model.User;
import com.Quizapp.quizApp.Model.UserAnswer;
import com.Quizapp.quizApp.Repository.QuizRepository;
import com.Quizapp.quizApp.Repository.UserAnswerRepository;
import com.Quizapp.quizApp.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class QuizServices {

    @Autowired
    QuizRepository quizRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserAnswerRepository userAnswerRepository;

    //method for save questions
    public String saveQuestion(List<QuizDTO> request){
        List<Quiz> question = new ArrayList<>();
        for(QuizDTO q : request){
            Quiz ques = new Quiz();
            ques.setCorrectAnswer(q.getCorrectAnswer());
            ques.setOptionA(q.getOptionA());
            ques.setOptionB(q.getOptionB());
            ques.setOptionC(q.getOptionC());
            ques.setOptionD(q.getOptionD());
            ques.setQuestion(q.getQuestion());
            question.add(ques);
        }
        quizRepository.saveAll(question);
        return "All question are saved";
    }

    //method for save name and show questions
    public StartResponseDTO startQuiz(StartDTO request){
        //save use
        User user = new User();
        user.setUserName(request.getName());
        user = userRepository.save(user);
        //get random question
        long count = quizRepository.count();
        int randomIndex = new Random().nextInt((int) count);
        Quiz quiz = quizRepository.findAll().get(randomIndex);
        //set responses
        StartResponseDTO response = new StartResponseDTO();
        response.setUserId(user.getUid());
        response.setUserName(user.getUserName());
        response.setQuestionId(quiz.getId());
        response.setQuestion(quiz.getQuestion());
        response.setOptionA(quiz.getOptionA());
        response.setOptionB(quiz.getOptionB());
        response.setOptionC(quiz.getOptionC());
        response.setOptionD(quiz.getOptionD());
        return response;
    }

    //method for submit answer
    public String submitAnswer(AnswerSubmitDTO dto){
        Quiz question = quizRepository.findById(dto.getQuestionId()).orElseThrow(() -> new RuntimeException("Invalid Question ID"));
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("Invalid User ID"));
        boolean isCorrect = question.getCorrectAnswer().equalsIgnoreCase(dto.getSelectedOption());
        //save useranswer table
        UserAnswer answer = new UserAnswer();
        answer.setUser(user);
        answer.setQuestion(question);
        answer.setSelectedOption(dto.getSelectedOption());
        answer.setCorrect(isCorrect);
        userAnswerRepository.save(answer);
        if (isCorrect) return "Correct Answer!";
        return "Wrong Answer!";
    }

    //next question method
    public StartResponseDTO getNextQuiz(int userId){
        //user
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Invalid User ID"));
        List<QuizDTO> attempted = quizRepository.findansweredQuestions(userId);
        if (attempted.size() == 5) return null;
        // Already answered question IDs
        List<Integer> ansid = userAnswerRepository.findAnsweredQuestionIds(userId);
        if (ansid.size() >= 5) {
            return null; // frontend will show RESULT PAGE
        }
        // Fetch unanswered questions
        Quiz nextQues = quizRepository.findRandomUnansweredQuestion(userId);
        if (nextQues == null) return null;
        Quiz next = nextQues;
        StartResponseDTO response = new StartResponseDTO();
        response.setUserId(user.getUid());
        response.setUserName(user.getUserName());
        response.setQuestionId(next.getId());
        response.setQuestion(next.getQuestion());
        response.setOptionA(next.getOptionA());
        response.setOptionB(next.getOptionB());
        response.setOptionC(next.getOptionC());
        response.setOptionD(next.getOptionD());
        return response;
    }

    //result method
    public FinalResultResponseDTO getResult(int userId){
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Invalid User ID"));
        List<UserAnswer> ans = userAnswerRepository.findByUserUid(userId);
        List<ResultDTO> resultList = new ArrayList<>();
        int correctCount = 0;
        for (UserAnswer answer : ans){
            ResultDTO dto = getDto(answer);
            if (answer.isCorrect()) correctCount++;
            resultList.add(dto);
        }
        FinalResultResponseDTO response = new FinalResultResponseDTO();
        response.setUserId(user.getUid());
        response.setUserName(user.getUserName());
        response.setQuiz(resultList);
        response.setTotalQuiz(5);
        response.setAttempted(ans.size());
        response.setCorrects(correctCount);
        return response;
    }
    //method for set dto userAnswerdto
    private static ResultDTO getDto(UserAnswer answer) {
        Quiz q = answer.getQuestion();
        ResultDTO dto = new ResultDTO();
        dto.setQuestionId(q.getId());
        dto.setQuestion(q.getQuestion());
        dto.setOptionA(q.getOptionA());
        dto.setOptionB(q.getOptionB());
        dto.setOptionC(q.getOptionC());
        dto.setOptionD(q.getOptionD());
        dto.setSelectedOption(answer.getSelectedOption());
        dto.setCorrectAnswer(q.getCorrectAnswer());
        dto.setCorrect(answer.isCorrect());
        return dto;
    }
}
