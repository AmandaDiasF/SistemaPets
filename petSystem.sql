-- ===============================================
-- SISTEMA DE GERENCIAMENTO DE PETS
-- ===============================================

-- Criar banco de dados
CREATE DATABASE IF NOT EXISTS sistema_pets_db;
USE sistema_pets_db;

-- ===============================================
-- Tabela de Usuários
-- ===============================================
CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL,
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================================
-- Tabela de Pets
-- ===============================================
CREATE TABLE pets (
    id INT PRIMARY KEY AUTO_INCREMENT,
    usuario_id INT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    data_nascimento DATE NOT NULL,
    raca VARCHAR(100) NOT NULL,
    sexo ENUM('Macho', 'Fêmea') NOT NULL,
    castrado BOOLEAN DEFAULT FALSE,
    vacinacao VARCHAR(500),
    pronto_adocao BOOLEAN DEFAULT FALSE,
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

-- ===============================================
-- Tabela de Recuperação de Senha
-- ===============================================
CREATE TABLE recuperacao_senha (
    id INT PRIMARY KEY AUTO_INCREMENT,
    usuario_id INT NOT NULL,
    token VARCHAR(255) UNIQUE NOT NULL,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_expiracao DATETIME,
    usado BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

-- ===============================================
-- Dados de Teste
-- ===============================================

-- Inserir usuários de teste
INSERT INTO usuarios (nome, email, senha) VALUES
('Maria Silva', 'maria@email.com', '123456'),
('João Santos', 'joao@email.com', '123456');

-- Inserir pets de teste
INSERT INTO pets (usuario_id, nome, data_nascimento, raca, sexo, castrado, vacinacao, pronto_adocao) VALUES
(1, 'Rex', '2020-01-15', 'Labrador', 'Macho', TRUE, 'Raiva, V8', FALSE),
(1, 'Luna', '2021-06-20', 'Poodle', 'Fêmea', FALSE, 'Raiva', FALSE),
(2, 'Max', '2019-03-10', 'Pastor Alemão', 'Macho', TRUE, 'Raiva, V8, Gripe', FALSE);
