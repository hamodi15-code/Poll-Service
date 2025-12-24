package com.pollsSystem.pollsSystem.service;

import com.pollsSystem.pollsSystem.dto.AnswerRequestDTO;
import com.pollsSystem.pollsSystem.dto.QuestionStatisticsResponse;
import com.pollsSystem.pollsSystem.dto.UserAnswersResponse;
import com.pollsSystem.pollsSystem.model.Answer;

import java.util.List;

public interface AnswerService {
    // ===== CRUD =====

    Answer getAnswerById(Long id);

    List<Answer> getAllAnswers();

    Answer createAnswer(AnswerRequestDTO request);

    void updateAnswer(Long id, AnswerRequestDTO request);

    void deleteAnswer(Long id);

    void deleteAnswersByUserId(Long userId);

    // ===== STATISTICS =====

    // By question id → how many users choose each option
    QuestionStatisticsResponse getQuestionStatistics(Long questionId);

    // By question id → total number of answers
    Long countTotalAnswersForQuestion(Long questionId);

    // By user id → answers of the user
    List<UserAnswersResponse> getUserAnswers(Long userId);

    // By user id → how many questions this user answered
    Long countQuestionsAnsweredByUser(Long userId);

    // All questions → statistics
    List<QuestionStatisticsResponse> getAllQuestionsStatistics();
}
