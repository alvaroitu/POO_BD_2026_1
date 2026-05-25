-- ============================================================
-- V1__create_tables.sql
-- Criacao das tabelas Clientes, Produtos e Pedidos
-- Schema da aula de Banco de Dados de 11/05/2026
-- ============================================================

CREATE TABLE IF NOT EXISTS Clientes (
    ID     INT PRIMARY KEY,
    Nome   VARCHAR(100) NOT NULL,
    Cidade VARCHAR(50),
    Idade  INT
);

CREATE TABLE IF NOT EXISTS Produtos (
    ID        INT PRIMARY KEY,
    Nome      VARCHAR(100) NOT NULL,
    Preco     DECIMAL(10, 2) NOT NULL,
    Categoria VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS Pedidos (
    ID         INT PRIMARY KEY,
    Data       DATE NOT NULL,
    ClienteID  INT NOT NULL,
    ProdutoID  INT NOT NULL,
    Quantidade INT NOT NULL,
    ValorTotal DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (ClienteID) REFERENCES Clientes(ID),
    FOREIGN KEY (ProdutoID) REFERENCES Produtos(ID)
);
