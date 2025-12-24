package com.pollsSystem.pollsSystem.repository;

import com.pollsSystem.pollsSystem.model.Answer;

import java.util.List;

public interface AnswerRepository {
    Answer getAnswerById(Long id) ;
    List<Answer> getAllAnswers();
    Long createAnswer (Answer answer);
    void updateAnswer (Answer answer, Long id);
    void deleteAnswer (Long id);
    void deleteAnswersByUserId(Long userId);


    // 1) כמה בחרו כל אפשרות בשאלה מסוימת
    List<Object[]> countAnswersByOptionRaw(Long questionId);

    // 2) כמה תשובות יש לשאלה מסוימת
    Long countTotalAnswersForQuestionRaw(Long questionId);

    // 3) תשובות של משתמש לכל שאלה
    List<Object[]> getUserAnswersRaw(Long userId);

    // 4) כמה שאלות המשתמש ענה
    Long countQuestionsAnsweredByUserRaw(Long userId);

    // 5) כל השאלות עם מספר המצביעים לכל אפשרות
    List<Object[]> getAllQuestionsStatisticsRaw();
}
