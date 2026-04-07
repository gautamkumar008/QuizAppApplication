package com.Quizapp.quizApp.DTO;

import java.util.List;

public class FinalResultResponseDTO {
    private int userId;
    private String userName;
    private int totalQuiz;
    private int attempted;
    private int corrects;
    private List<ResultDTO> quiz;


    public int getTotalQuiz() {
        return totalQuiz;
    }

    public void setTotalQuiz(int totalQuiz) {
        this.totalQuiz = totalQuiz;
    }

    public int getAttempted() {
        return attempted;
    }

    public void setAttempted(int attempted) {
        this.attempted = attempted;
    }

    public int getCorrects() {
        return corrects;
    }

    public void setCorrects(int corrects) {
        this.corrects = corrects;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<ResultDTO> getQuiz() {
        return quiz;
    }

    public void setQuiz(List<ResultDTO> quiz) {
        this.quiz = quiz;
    }
}
