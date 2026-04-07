package com.Quizapp.quizApp.Repository;

import com.Quizapp.quizApp.DTO.QuizDTO;
import com.Quizapp.quizApp.Model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizRepository extends JpaRepository<Quiz,Integer> {
//    List<Quiz> findByIdNotIn(List<Integer> ids);

    @Query(value = "SELECT * FROM quiz q " +
            "WHERE q.id NOT IN (" +
            "   SELECT ua.question_id FROM user_answer ua WHERE ua.user_id = ?1" +
            ") ORDER BY RAND() LIMIT 1",
            nativeQuery = true)
    Quiz findRandomUnansweredQuestion(int userId);

    @Query(value = "SELECT correct_answer, option_a, option_b, option_c, option_a,question FROM quiz q  WHERE q.id IN(SELECT ua.question_id FROM user_answer ua WHERE ua.user_id = ?1 )",nativeQuery = true)
    List<QuizDTO> findansweredQuestions(int userId);


}
