CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE IF NOT EXISTS usuario (
    id integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome varchar(100) NOT NULL,
    email varchar(160) NOT NULL UNIQUE,
    senha text NOT NULL,
    ativo boolean NOT NULL DEFAULT true
);

CREATE TABLE IF NOT EXISTS produto (
    id integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome varchar(100) NOT NULL UNIQUE,
    descricao text NOT NULL,
    preco numeric(10, 2) NOT NULL CHECK (preco >= 0),
    icone varchar(16) NOT NULL,
    ativo boolean NOT NULL DEFAULT true
);

CREATE TABLE IF NOT EXISTS pedido (
    id integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id integer NOT NULL REFERENCES usuario(id),
    data_hora timestamptz NOT NULL DEFAULT now(),
    total numeric(10, 2) NOT NULL CHECK (total >= 0)
);

CREATE TABLE IF NOT EXISTS pedido_item (
    id integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id integer NOT NULL REFERENCES pedido(id),
    produto_id integer NOT NULL REFERENCES produto(id),
    quantidade integer NOT NULL CHECK (quantidade > 0),
    preco_unitario numeric(10, 2) NOT NULL CHECK (preco_unitario >= 0)
);

INSERT INTO produto (nome, descricao, preco, icone) VALUES
    ('Notebook', 'Notebook para trabalho e estudos.', 3500.00, '💻'),
    ('Mouse', 'Mouse óptico USB.', 80.00, '🖱️'),
    ('Teclado Mecânico', 'Teclado mecânico para produtividade.', 250.00, '⌨️'),
    ('Monitor', 'Monitor para estação de trabalho.', 1200.00, '🖥️'),
    ('Headset', 'Headset para aulas e reuniões.', 180.00, '🎧')
ON CONFLICT (nome) DO NOTHING;

INSERT INTO usuario (nome, email, senha)
VALUES ('Carlos Lima', 'carlos@loja.test', crypt('loja1234', gen_salt('bf', 10)))
ON CONFLICT (email) DO NOTHING;
