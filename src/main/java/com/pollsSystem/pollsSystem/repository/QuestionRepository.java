package com.pollsSystem.pollsSystem.repository;

import com.pollsSystem.pollsSystem.model.Question;


import java.util.List;

public interface QuestionRepository {
    Question getQuestionById(Long id) ;
    List<Question> getAllQuestions();
    Long createQuestion (Question question);
    void updateQuestion (Question question, Long id);
    void deleteQuestion (Long id);
}
