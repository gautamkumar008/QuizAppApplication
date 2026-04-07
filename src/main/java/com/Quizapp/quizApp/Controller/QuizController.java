package com.Quizapp.quizApp.Controller;

import com.Quizapp.quizApp.DTO.*;
import com.Quizapp.quizApp.Services.QuizServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    QuizServices quizServices;

    //api for save questions
    @PostMapping("/save")
    public String saveQuestion(@RequestBody List<QuizDTO> quizDTO){
        return quizServices.saveQuestion(quizDTO);
    }

    //api for quiz start
    @PostMapping("/start")
    public StartResponseDTO startQuiz(@RequestBody StartDTO request){
        return quizServices.startQuiz(request);
    }

    //api for submit
    @PostMapping("/submit")
    public String submitAnswer(@RequestBody AnswerSubmitDTO dto){
        return quizServices.submitAnswer(dto);
    }

    //api for next Question
    @GetMapping("/next/{userId}")
    public Object getNext(@PathVariable int userId){
        StartResponseDTO response = quizServices.getNextQuiz(userId);
        if (response == null) return "Quiz Finished";
        return response;
    }

    //api for result
    @GetMapping("/result/{userId}")
    public FinalResultResponseDTO getResult(@PathVariable int userId){
        return quizServices.getResult(userId);
    }
}
