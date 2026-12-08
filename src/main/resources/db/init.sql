CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE IF NOT EXISTS produtos (
    id integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome varchar(100) NOT NULL UNIQUE,
    descricao text NOT NULL,
    preco numeric(10, 2) NOT NULL CHECK (preco >= 0),
    icone varchar(16) NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome varchar(100) NOT NULL,
    email varchar(160) NOT NULL UNIQUE,
    senha_hash text NOT NULL
);

CREATE TABLE IF NOT EXISTS carrinho_itens (
    carrinho varchar(64) NOT NULL,
    produto_id integer NOT NULL REFERENCES produtos(id),
    quantidade integer NOT NULL CHECK (quantidade > 0),
    PRIMARY KEY (carrinho, produto_id)
);

INSERT INTO produtos (nome, descricao, preco, icone) VALUES
    ('Notebook', 'Notebook para trabalho e estudos.', 3500.00, '💻'),
    ('Mouse', 'Mouse óptico USB.', 80.00, '🖱️'),
    ('Teclado Mecânico', 'Teclado mecânico para produtividade.', 250.00, '⌨️'),
    ('Monitor', 'Monitor para estação de trabalho.', 1200.00, '🖥️'),
    ('Headset', 'Headset para aulas e reuniões.', 180.00, '🎧')
ON CONFLICT (nome) DO NOTHING;

INSERT INTO usuarios (nome, email, senha_hash)
VALUES ('Cliente', 'cliente@loja.test', crypt('loja1234', gen_salt('bf', 10)))
ON CONFLICT (email) DO NOTHING;
