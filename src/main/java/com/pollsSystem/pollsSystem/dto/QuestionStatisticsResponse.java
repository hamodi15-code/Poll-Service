package com.pollsSystem.pollsSystem.dto;

public class QuestionStatisticsResponse {
    private Long questionId;

    private Long option1Count;
    private Long option2Count;
    private Long option3Count;
    private Long option4Count;

    private Long totalAnswers;

    public QuestionStatisticsResponse() {
    }

    public QuestionStatisticsResponse(Long questionId,
                                      Long option1Count,
                                      Long option2Count,
                                      Long option3Count,
                                      Long option4Count,
                                      Long totalAnswers) {
        this.questionId = questionId;
        this.option1Count = option1Count;
        this.option2Count = option2Count;
        this.option3Count = option3Count;
        this.option4Count = option4Count;
        this.totalAnswers = totalAnswers;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public Long getOption1Count() {
        return option1Count;
    }

    public Long getOption2Count() {
        return option2Count;
    }

    public Long getOption3Count() {
        return option3Count;
    }

    public Long getOption4Count() {
        return option4Count;
    }

    public Long getTotalAnswers() {
        return totalAnswers;
    }
}
