package com.pollsSystem.pollsSystem.controller;

import com.pollsSystem.pollsSystem.dto.AnswerRequestDTO;
import com.pollsSystem.pollsSystem.dto.QuestionStatisticsResponse;
import com.pollsSystem.pollsSystem.dto.UserAnswersResponse;
import com.pollsSystem.pollsSystem.model.Answer;
import com.pollsSystem.pollsSystem.service.AnswerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
public class AnswerController {

    @Autowired
    private AnswerService answerService;



    @GetMapping("/{id}")
    public Answer getAnswerById(@PathVariable Long id) {
        return answerService.getAnswerById(id);
    }

    @GetMapping
    public List<Answer> getAllAnswers() {
        return answerService.getAllAnswers();
    }

    @PostMapping
    public Answer createAnswer(@RequestBody AnswerRequestDTO request) {
        return answerService.createAnswer(request);
    }

    @PutMapping("/{id}")
    public void updateAnswer(@PathVariable Long id,
                             @RequestBody AnswerRequestDTO request) {
        answerService.updateAnswer(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteAnswer(@PathVariable Long id) {
        answerService.deleteAnswer(id);
    }

    @DeleteMapping("/user/{userId}")
    public void deleteAnswersByUser(@PathVariable Long userId) {
        answerService.deleteAnswersByUserId(userId);
    }


    // ===== STATISTICS =====

    @GetMapping("/statistics/question/{questionId}")
    public QuestionStatisticsResponse getQuestionStatistics(@PathVariable Long questionId) {
        return answerService.getQuestionStatistics(questionId);
    }

    @GetMapping("/statistics/question/{questionId}/total")
    public Long countTotalAnswersForQuestion(@PathVariable Long questionId) {
        return answerService.countTotalAnswersForQuestion(questionId);
    }

    @GetMapping("/statistics/user/{userId}")
    public List<UserAnswersResponse> getUserAnswers(@PathVariable Long userId) {
        return answerService.getUserAnswers(userId);
    }

    @GetMapping("/statistics/user/{userId}/count")
    public Long countQuestionsAnsweredByUser(@PathVariable Long userId) {
        return answerService.countQuestionsAnsweredByUser(userId);
    }

    @GetMapping("/statistics/questions")
    public List<QuestionStatisticsResponse> getAllQuestionsStatistics() {
        return answerService.getAllQuestionsStatistics();
    }
}

