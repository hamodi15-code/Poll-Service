package com.pollsSystem.pollsSystem.service;

import com.pollsSystem.pollsSystem.dto.AnswerRequestDTO;
import com.pollsSystem.pollsSystem.dto.QuestionStatisticsResponse;
import com.pollsSystem.pollsSystem.dto.UserAnswersResponse;
import com.pollsSystem.pollsSystem.model.Answer;
import com.pollsSystem.pollsSystem.repository.AnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnswerServiceImpl implements AnswerService {
    @Autowired
    AnswerRepository answerRepository;

    RestTemplate restTemplate = new RestTemplate();

    @Value("${services.user.base-url}")
    private String userServiceBaseUrl;

    @Override
    public Answer getAnswerById(Long id) {
        return answerRepository.getAnswerById(id);
    }

    @Override
    public List<Answer> getAllAnswers() {
        return answerRepository.getAllAnswers();
    }

    @Override
    public Answer createAnswer(AnswerRequestDTO request) {
        // validate user exists (User Service – port 8080)
        try {
            restTemplate.getForObject(
                    userServiceBaseUrl + "/api/users/" + request.getUserId(),
                    Object.class
            );
        } catch (Exception e) {
            throw new RuntimeException("User does not exist");
        }

        Answer answer = new Answer(
                null,
                request.getUserId(),
                request.getQuestionId(),
                request.getSelectedOption()
        );

        Long id = answerRepository.createAnswer(answer);
        return answerRepository.getAnswerById(id);
    }

    @Override
    public void updateAnswer(Long id, AnswerRequestDTO request) {
        Answer existing = answerRepository.getAnswerById(id);
        if (existing == null) {
            return;
        }

        Answer updated = new Answer(
                id,
                request.getUserId(),
                request.getQuestionId(),
                request.getSelectedOption()
        );

        answerRepository.updateAnswer(updated, id);
    }

    @Override
    public void deleteAnswer(Long id) {
        answerRepository.deleteAnswer(id);
    }

    @Override
    public void deleteAnswersByUserId(Long userId) {
        answerRepository.deleteAnswersByUserId(userId);
    }

    @Override
    public QuestionStatisticsResponse getQuestionStatistics(Long questionId) {
        List<Object[]> raw = answerRepository.countAnswersByOptionRaw(questionId);

        Map<Integer, Long> counts = new HashMap<>();
        for (Object[] row : raw) {
            counts.put(
                    ((Number) row[0]).intValue(),   // selected_option
                    ((Number) row[1]).longValue()  // count
            );
        }

        Long total = answerRepository.countTotalAnswersForQuestionRaw(questionId);

        return new QuestionStatisticsResponse(
                questionId,
                counts.getOrDefault(1, 0L),
                counts.getOrDefault(2, 0L),
                counts.getOrDefault(3, 0L),
                counts.getOrDefault(4, 0L),
                total
        );

    }

    @Override
    public Long countTotalAnswersForQuestion(Long questionId) {
        return answerRepository.countTotalAnswersForQuestionRaw(questionId);
    }

    @Override
    public List<UserAnswersResponse> getUserAnswers(Long userId) {
        List<Object[]> raw = answerRepository.getUserAnswersRaw(userId);

        return raw.stream()
                .map(row -> new UserAnswersResponse(
                        ((Number) row[0]).longValue(), // questionId
                        (String) row[1],               // questionTitle
                        ((Number) row[2]).intValue()   // selectedOption
                ))
                .collect(Collectors.toList());
    }


    @Override
    public Long countQuestionsAnsweredByUser(Long userId) {
        return answerRepository.countQuestionsAnsweredByUserRaw(userId);
    }

    @Override
    public List<QuestionStatisticsResponse> getAllQuestionsStatistics() {
        List<Object[]> raw = answerRepository.getAllQuestionsStatisticsRaw();
        Map<Long, QuestionStatisticsResponse> map = new HashMap<>();

        for (Object[] row : raw) {
            Long questionId = ((Number) row[0]).longValue();
            int option = ((Number) row[1]).intValue();
            long count = ((Number) row[2]).longValue();

            map.putIfAbsent(questionId,
                    new QuestionStatisticsResponse(questionId, 0L, 0L, 0L, 0L, 0L));

            QuestionStatisticsResponse res = map.get(questionId);

            switch (option) {
                case 1 -> res = new QuestionStatisticsResponse(
                        questionId,
                        count,
                        res.getOption2Count(),
                        res.getOption3Count(),
                        res.getOption4Count(),
                        res.getTotalAnswers() + count
                );
                case 2 -> res = new QuestionStatisticsResponse(
                        questionId,
                        res.getOption1Count(),
                        count,
                        res.getOption3Count(),
                        res.getOption4Count(),
                        res.getTotalAnswers() + count
                );
                case 3 -> res = new QuestionStatisticsResponse(
                        questionId,
                        res.getOption1Count(),
                        res.getOption2Count(),
                        count,
                        res.getOption4Count(),
                        res.getTotalAnswers() + count
                );
                case 4 -> res = new QuestionStatisticsResponse(
                        questionId,
                        res.getOption1Count(),
                        res.getOption2Count(),
                        res.getOption3Count(),
                        count,
                        res.getTotalAnswers() + count
                );
            }

            map.put(questionId, res);
        }

        return new ArrayList<>(map.values());
    }
}
