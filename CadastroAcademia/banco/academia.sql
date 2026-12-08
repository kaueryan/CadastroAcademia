CREATE DATABASE IF NOT EXISTS academia;

USE academia;

CREATE TABLE IF NOT EXISTS aluno (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100),
    idade INT,
    peso FLOAT,
    altura FLOAT,
    objetivo VARCHAR(150)
);

-- Para conferir os cadastros:
SELECT * FROM aluno;
