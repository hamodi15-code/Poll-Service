package com.pollsSystem.pollsSystem.controller;

import com.pollsSystem.pollsSystem.dto.QuestionRequestDTO;
import com.pollsSystem.pollsSystem.model.Question;
import com.pollsSystem.pollsSystem.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/questions")
public class QuestionController {
    @Autowired
    private  QuestionService questionService;

    @GetMapping("/{id}")
    public Question getQuestionById(@PathVariable Long id) {
        return questionService.getQuestionById(id);
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @PostMapping
    public Question createQuestion(@RequestBody QuestionRequestDTO request) {
        return questionService.createQuestion(request);
    }

    @PutMapping("/{id}")
    public void updateQuestion(@PathVariable Long id,
                               @RequestBody QuestionRequestDTO request) {
        questionService.updateQuestion(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
    }



}
