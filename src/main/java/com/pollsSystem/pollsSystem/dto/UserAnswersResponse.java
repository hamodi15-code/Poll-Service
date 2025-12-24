package com.pollsSystem.pollsSystem.dto;

public class UserAnswersResponse {
    private Long questionId;
    private String questionTitle;
    private Integer selectedOption;

    public UserAnswersResponse() {
    }

    public UserAnswersResponse(Long questionId, String questionTitle, Integer selectedOption) {
        this.questionId = questionId;
        this.questionTitle = questionTitle;
        this.selectedOption = selectedOption;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public String getQuestionTitle() {
        return questionTitle;
    }

    public Integer getSelectedOption() {
        return selectedOption;
    }
}
