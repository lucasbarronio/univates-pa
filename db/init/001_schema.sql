CREATE TABLE produtos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    preco NUMERIC(10, 2),
    em_estoque BOOLEAN DEFAULT true,
    categoria VARCHAR(100)
);

CREATE TABLE clientes (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(225) NOT NULL,
    email VARCHAR(225) NOT NULL,
    data_cadastro DATE DEFAULT CURRENT_DATE
);

CREATE TABLE nota_fiscal (
    cliente INT NOT NULL,
    produto INT NOT NULL,
    quantidade INT DEFAULT 1,
    PRIMARY KEY (cliente, produto),
    FOREIGN KEY (cliente) REFERENCES clientes(id),
    FOREIGN KEY (produto) REFERENCES produtos(id)
);

CREATE VIEW produtos_caros AS
SELECT
    nome,
    preco
FROM produtos
WHERE preco > 50;

CREATE VIEW clientes_estreia AS
SELECT
    nome,
    email
FROM clientes
WHERE data_cadastro <= DATE '2026-08-05';

CREATE VIEW v_notas_fiscais AS
SELECT
    c.id AS cliente_id,
    c.nome AS cliente,
    c.email,
    nf.produto AS produto_id,
    p.nome AS produto,
    p.preco,
    nf.quantidade,
    (p.preco * nf.quantidade) AS valor_total
FROM nota_fiscal nf
INNER JOIN clientes c
    ON nf.cliente = c.id
INNER JOIN produtos p
    ON nf.produto = p.id;