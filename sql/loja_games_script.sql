-- Apagar Banco de Dados 
DROP DATABASE db_lojagames;
 
-- Recriar o Banco de dados 
CREATE DATABASE db_lojagames;
 
-- Selecionar o Banco de Dados 
USE db_lojagames;

-- Criar tabelas
CREATE TABLE tb_categorias (
  id BIGINT NOT NULL AUTO_INCREMENT,
  tipo VARCHAR(100) NOT NULL,
  descricao VARCHAR(1000) NOT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE tb_produtos (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  descricao VARCHAR(1000) NOT NULL,
  preco DECIMAL(10,2) NOT NULL,
  estoque INT NOT NULL,
  condicao VARCHAR(20),
  plataforma VARCHAR(20),
  garantia_meses INT,
  imagem_url VARCHAR(500),
  categoria_id BIGINT,
  PRIMARY KEY (id),
  FOREIGN KEY (categoria_id) REFERENCES tb_categorias(id)
);

-- CATEGORIAS 
INSERT INTO tb_categorias (tipo, descricao) VALUES
  ('Consoles', 'Videogames e acessórios de todas as plataformas'),
  ('Jogos', 'Jogos físicos e digitais para todas as plataformas'),
  ('Periféricos', 'Controles, headsets, volantes e outros acessórios gamers'),
  ('Colecionáveis', 'Action figures, posters e itens de coleção geek'),
  ('Realidade Virtual', 'Óculos VR, sensores e jogos imersivos de realidade virtual');

-- PRODUTOS
-- Atenção: os enums (Condição e Plataforma) são salvos como TEXTO, use exatamente: NOVO, LACRADO, USADO e PC, PS5, XBOX, SWITCH, VR, OUTROS
INSERT INTO tb_produtos
  (nome, descricao, preco, estoque, condicao, plataforma, garantia_meses, imagem_url, categoria_id)
VALUES
  ('Meta Quest 3s Xbox Edition', 'Novo, original e com garantia', 3666.56, 12, 'LACRADO', 'VR', 12,
   'https://ik.imagekit.io/hnkqnvn7cu/Meta%20Quest%203s%20Xbox%20Edition?updatedAt=1760732524892', 5),
  ('Controle Xbox Series', 'Controle sem fio oficial compatível com Xbox e PC', 499.90, 25, 'NOVO', 'XBOX', 12,
   'https://ik.imagekit.io/hnkqnvn7cu/Controle%20Xbox%20Series?updatedAt=1760732510023', 3),
  ('The Last of Us Part II Remastered', 'Jogo de ação/aventura para PS5', 249.90, 30, 'NOVO', 'PS5', 3,
   'https://ik.imagekit.io/hnkqnvn7cu/The%20Last%20of%20Us%20Part%20II%20Remastered?updatedAt=1760732544531', 2),
  ('Nintendo Switch OLED', 'Console Nintendo Switch modelo OLED - branco', 2299.90, 8, 'NOVO', 'SWITCH', 12,
   'https://ik.imagekit.io/hnkqnvn7cu/Nintendo%20Switch%20OLED%20-%20bco?updatedAt=1760732562194', 1),
  ('Headset HyperX Cloud II', 'Headset gamer com som 7.1 para PC e consoles', 399.90, 18, 'NOVO', 'PC', 24,
   'https://ik.imagekit.io/hnkqnvn7cu/Headset%20HyperX%20Cloud%20II?updatedAt=1760732736608', 3);