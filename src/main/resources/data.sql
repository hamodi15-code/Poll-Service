-- Insert initial questions
INSERT INTO questions (title, first_answer, second_answer, third_answer, fourth_answer)
VALUES
    ('What is your favorite programming language?', 'Java', 'Python', 'JavaScript', 'C++'),
    ('How often do you code?', 'Daily', 'Weekly', 'Monthly', 'Rarely'),
    ('Which OS do you prefer?', 'Windows', 'macOS', 'Linux', 'Other');

-- Insert initial answers
INSERT INTO answers (user_id, question_id, selected_option)
VALUES
    (1, 1, 2),  -- Mohamed answered Question 1: Python
    (2, 1, 1),  -- Lina answered Question 1: Java
    (3, 2, 1),  -- David answered Question 2: Daily
    (1, 3, 3);  -- Mohamed answered Question 3: Linux
