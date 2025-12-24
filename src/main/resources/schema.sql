DROP TABLE IF EXISTS questions;
DROP TABLE IF EXISTS answers;

CREATE TABLE questions (
                           id INT PRIMARY KEY AUTO_INCREMENT,
                           title VARCHAR(100) NOT NULL DEFAULT '',
                           first_answer VARCHAR(100) NOT NULL DEFAULT '',
                           second_answer VARCHAR(100) NOT NULL DEFAULT '',
                           third_answer VARCHAR(100) NOT NULL DEFAULT '',
                           fourth_answer VARCHAR(100) NOT NULL DEFAULT ''

);

CREATE TABLE answers (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         user_id INT NOT NULL,
                         question_id INT NOT NULL,
                         selected_option INT NOT NULL,
                         FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);

