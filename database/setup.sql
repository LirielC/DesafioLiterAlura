-- Script de configuração do banco de dados LiterAlura
-- Execute este script no PostgreSQL antes de rodar a aplicação

-- Criar banco de dados (executar como superusuário)
CREATE DATABASE literalura;

-- Conectar ao banco de dados
\c literalura;

-- As tabelas serão criadas automaticamente pelo Hibernate
-- Este é apenas um script de referência

-- Caso precise verificar as tabelas criadas:
-- SELECT table_name FROM information_schema.tables WHERE table_schema = 'public';

-- Caso precise limpar os dados (CUIDADO: Remove todos os dados!)
-- TRUNCATE TABLE livros CASCADE;
-- TRUNCATE TABLE autores CASCADE;

-- Consultas úteis para verificação:

-- Ver todos os livros
-- SELECT l.id, l.titulo, l.idioma, l.numero_downloads, a.nome as autor 
-- FROM livros l 
-- JOIN autores a ON l.autor_id = a.id;

-- Ver todos os autores com seus livros
-- SELECT a.nome, a.ano_nascimento, a.ano_falecimento, COUNT(l.id) as total_livros
-- FROM autores a
-- LEFT JOIN livros l ON l.autor_id = a.id
-- GROUP BY a.id, a.nome, a.ano_nascimento, a.ano_falecimento;

-- Top 10 livros mais baixados
-- SELECT l.titulo, a.nome as autor, l.numero_downloads
-- FROM livros l
-- JOIN autores a ON l.autor_id = a.id
-- ORDER BY l.numero_downloads DESC
-- LIMIT 10;
