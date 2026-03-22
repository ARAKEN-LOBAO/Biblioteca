-- Script completo para criação do schema e das tabelas do sistema de Biblioteca

-- --------------------------------------------------------------------------------
-- CRIAÇÃO DO SCHEMA (BANCO DE DADOS)
-- --------------------------------------------------------------------------------

-- Cria o schema (banco de dados) "biblioteca" se ele ainda não existir.
-- CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci: Configurações recomendadas
-- para suportar uma ampla gama de caracteres, incluindo acentos e símbolos.
CREATE SCHEMA IF NOT EXISTS `biblioteca`
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Seleciona o schema "biblioteca" para que os comandos seguintes (CREATE TABLE)
-- sejam executados dentro dele.
USE `biblioteca`;

-- --------------------------------------------------------------------------------
-- APAGAR TABELAS (OPCIONAL - USE COM CUIDADO)
-- --------------------------------------------------------------------------------
-- Se precisar recomeçar do zero, descomente (remova os --) as linhas abaixo.
-- ATENÇÃO: ISSO APAGA TODOS OS DADOS DAS TABELAS.
-- DROP TABLE IF EXISTS `emprestimos`;
-- DROP TABLE IF EXISTS `livros`;
-- DROP TABLE IF EXISTS `alunos`;

-- --------------------------------------------------------------------------------
-- CRIAÇÃO DAS TABELAS
-- --------------------------------------------------------------------------------

-- Tabela alunos: Armazena as informações dos alunos.
CREATE TABLE IF NOT EXISTS `alunos` (
    `id_aluno` INT AUTO_INCREMENT PRIMARY KEY,
    `nome_aluno` VARCHAR(100) NOT NULL,
    `matricula` VARCHAR(20) NOT NULL UNIQUE,
    `data_nascimento` DATE
);

-- Tabela livros: Armazena as informações dos livros da biblioteca.
CREATE TABLE IF NOT EXISTS `livros` (
    `id_livro` INT AUTO_INCREMENT PRIMARY KEY,
    `titulo` VARCHAR(150) NOT NULL,
    `autor` VARCHAR(100),
    `ano_publicacao` INT,
    `quantidade_estoque` INT DEFAULT 0
);

-- Tabela emprestimos: Registra os empréstimos de livros para os alunos.
CREATE TABLE IF NOT EXISTS `emprestimos` (
    `id_emprestimo` INT AUTO_INCREMENT PRIMARY KEY,
    `id_aluno` INT NOT NULL,
    `id_livro` INT NOT NULL,
    `data_emprestimo` DATE DEFAULT (CURRENT_DATE),
    `data_devolucao` DATE,
    FOREIGN KEY (`id_aluno`) REFERENCES `alunos`(`id_aluno`),
    FOREIGN KEY (`id_livro`) REFERENCES `livros`(`id_livro`)
);

-- --------------------------------------------------------------------------------
-- MENSAGEM DE CONCLUSÃO
-- --------------------------------------------------------------------------------
SELECT 'Schema biblioteca e tabelas verificados/criados com sucesso!' AS `Status do Script`;