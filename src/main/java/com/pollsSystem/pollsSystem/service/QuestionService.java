package com.pollsSystem.pollsSystem.service;

import com.pollsSystem.pollsSystem.dto.QuestionRequestDTO;
import com.pollsSystem.pollsSystem.model.Question;

import java.util.List;

public interface QuestionService {
    Question getQuestionById(Long id);

    List<Question> getAllQuestions();

    Question createQuestion(QuestionRequestDTO request);

    void updateQuestion(Long id, QuestionRequestDTO request);

    void deleteQuestion(Long id);
}
