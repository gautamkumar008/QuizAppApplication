package com.Quizapp.quizApp.Repository;

import com.Quizapp.quizApp.Model.UserAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserAnswerRepository extends JpaRepository<UserAnswer, Integer> {

    @Query("SELECT ua.question.id FROM UserAnswer ua WHERE ua.user.uid = :userId")
    List<Integer> findAnsweredQuestionIds(int userId);

    @Query("SELECT ua FROM UserAnswer ua WHERE ua.user.uid = :userId")
    List<UserAnswer> findByUserUid(int userId);
}
