package com.pollsSystem.pollsSystem.repository;

import com.pollsSystem.pollsSystem.model.Question;
import com.pollsSystem.pollsSystem.repository.mapper.QuestionRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class QuestionRepositoryImpl implements QuestionRepository {

    private static final String QUESTION_TABLE_NAME = "questions";

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public Question getQuestionById(Long id) {
        String sql = "SELECT * FROM " + QUESTION_TABLE_NAME + " WHERE id = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new QuestionRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<Question> getAllQuestions() {
        String sql = "SELECT * FROM " + QUESTION_TABLE_NAME;
        return jdbcTemplate.query(sql,new QuestionRowMapper());
    }

    @Override
    public Long createQuestion(Question question) {
        String sql = "INSERT INTO " + QUESTION_TABLE_NAME +
                " (title, first_answer, second_answer, third_answer, fourth_answer) VALUES (?, ?, ?, ?, ?)" ;

        jdbcTemplate.update(
                sql,
                question.getTitle(),
                question.getFirstAnswer(),
                question.getSecondAnswer(),
                question.getThirdAnswer(),
                question.getFourthAnswer()
        );

        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }

    @Override
    public void updateQuestion(Question question, Long id) {
        String sql = "UPDATE " + QUESTION_TABLE_NAME +
                " SET title = ?, first_answer = ?, second_answer = ?, third_answer = ?, fourth_answer = ?" +
                " WHERE id = ?";

        jdbcTemplate.update(sql,
                question.getTitle(),
                question.getFirstAnswer(),
                question.getSecondAnswer(),
                question.getThirdAnswer(),
                question.getFourthAnswer(),
                id
        );

    }


    @Override
    public void deleteQuestion(Long id) {
        String sql = "DELETE FROM " + QUESTION_TABLE_NAME + " WHERE id = ?";
        jdbcTemplate.update(sql,id);
    }
}
