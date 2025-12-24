package com.pollsSystem.pollsSystem.service;

import com.pollsSystem.pollsSystem.dto.QuestionRequestDTO;
import com.pollsSystem.pollsSystem.model.Question;
import com.pollsSystem.pollsSystem.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class QuestionServiceImpl implements QuestionService {
    @Autowired
    QuestionRepository questionRepository;

    @Override
    public Question getQuestionById(Long id) {
        return questionRepository.getQuestionById(id);
    }

    @Override
    public List<Question> getAllQuestions() {
        return  questionRepository.getAllQuestions();
    }

    @Override
    public Question createQuestion(QuestionRequestDTO request) {
        Question question = new Question(
                null,
                request.getTitle(),
                request.getFirstAnswer(),
                request.getSecondAnswer(),
                request.getThirdAnswer(),
                request.getFourthAnswer()
        );

        Long id = questionRepository.createQuestion(question);
        return questionRepository.getQuestionById(id);
    }

    @Override
    public void updateQuestion(Long id, QuestionRequestDTO request) {
        Question existing = questionRepository.getQuestionById(id);
        if (existing == null) {
            return;
        }

        Question updated = new Question(
                id,
                request.getTitle(),
                request.getFirstAnswer(),
                request.getSecondAnswer(),
                request.getThirdAnswer(),
                request.getFourthAnswer()
        );

        questionRepository.updateQuestion(updated, id);
    }

    @Override
    public void deleteQuestion(Long id) {
            questionRepository.deleteQuestion(id);
    }

}
