package com.pollsSystem.pollsSystem.repository;

import com.pollsSystem.pollsSystem.model.Answer;
import com.pollsSystem.pollsSystem.repository.mapper.AnswerRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnswerRepositoryImpl implements AnswerRepository {

    private static final String ANSWER_TABLE_NAME = "answers";

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public Answer getAnswerById(Long id) {
        String sql = "SELECT * FROM " + ANSWER_TABLE_NAME + " WHERE id = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new AnswerRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<Answer> getAllAnswers() {
        String sql = "SELECT * FROM " + ANSWER_TABLE_NAME;
        return jdbcTemplate.query(sql, new AnswerRowMapper());
    }

    @Override
    public Long createAnswer(Answer answer) {
        String sql = "INSERT INTO " + ANSWER_TABLE_NAME +
                " (user_id, question_id, selected_option) VALUES (?, ?, ?)";

        jdbcTemplate.update(sql,
                answer.getUserId(),
                answer.getQuestionId(),
                answer.getSelectedOption()
        );

        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }

    @Override
    public void updateAnswer(Answer answer, Long id) {
        String sql = "UPDATE " + ANSWER_TABLE_NAME +
                " SET user_id = ?, question_id = ?, selected_option = ? " +
                " WHERE id = ?";

        jdbcTemplate.update(sql,
                answer.getUserId(),
                answer.getQuestionId(),
                answer.getSelectedOption(),
                id
        );

    }

    @Override
    public void deleteAnswer(Long id) {
        String sql = "DELETE FROM " + ANSWER_TABLE_NAME + " WHERE id = ?";
        jdbcTemplate.update(sql,id);
    }

    @Override
    public void deleteAnswersByUserId(Long userId) {
        String sql = "DELETE FROM " + ANSWER_TABLE_NAME + " WHERE user_id = ?";
        jdbcTemplate.update(sql,userId);
    }

    @Override
    public List<Object[]> countAnswersByOptionRaw(Long questionId) {
        String sql = """
        SELECT selected_option, COUNT(*) 
        FROM answers
        WHERE question_id = ?
        GROUP BY selected_option
        """;

        return jdbcTemplate.query(sql,
                (rs, rowNum) -> new Object[]{
                        rs.getInt("selected_option"),
                        rs.getLong("COUNT(*)")
                },
                questionId
        );
    }

    @Override
    public Long countTotalAnswersForQuestionRaw(Long questionId) {
        String sql = "SELECT COUNT(*) FROM answers WHERE question_id = ?";
        return jdbcTemplate.queryForObject(sql, Long.class, questionId);
    }

    @Override
    public List<Object[]> getUserAnswersRaw(Long userId) {
        String sql = """
        SELECT a.question_id, q.title, a.selected_option
        FROM answers a
        JOIN questions q ON a.question_id = q.id
        WHERE a.user_id = ?
    """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Object[]{
                        rs.getLong("question_id"),
                        rs.getString("title"),
                        rs.getInt("selected_option")
                },
                userId
        );

    }

    @Override
    public Long countQuestionsAnsweredByUserRaw(Long userId) {
        String sql = "SELECT COUNT(DISTINCT question_id) FROM answers WHERE user_id = ?";
        return jdbcTemplate.queryForObject(sql, Long.class, userId);
    }

    @Override
    public List<Object[]> getAllQuestionsStatisticsRaw() {
        String sql = """
        SELECT question_id, selected_option, COUNT(*) AS total
        FROM answers
        GROUP BY question_id, selected_option
        """;

        return jdbcTemplate.query(sql,
                (rs, rowNum) -> new Object[]{
                        rs.getLong("question_id"),
                        rs.getInt("selected_option"),
                        rs.getLong("total")
                }
        );
    }
}
