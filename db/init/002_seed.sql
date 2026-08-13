INSERT INTO produtos (nome, preco, categoria)
VALUES
    ('Caneta', 3.90, 'Colégio'),
    ('Mochila', 89.00, 'Colégio'),
    ('Estojo', 24.90, 'Colégio'),
    ('Celular', 799.90, 'Dispositivos'),
    ('Caderno Simples', 15.00, 'Colégio'),
    ('Fichário', 20.90, 'Colégio');


INSERT INTO clientes (nome, email, data_cadastro)
VALUES
    ('Lucas Barronio', 'lucas@universo.univates.br', CURRENT_DATE),
    ('Rodolfo Portella', 'rodolfo@univates.br', CURRENT_DATE),
    ('João Pedro', 'joao@universo.univates.br', DATE '2026-08-10');


INSERT INTO nota_fiscal (cliente, produto, quantidade)
VALUES
    (1, 2, 1),
    (1, 4, 1),
    (2, 1, 3),
    (2, 3, 1),
    (2, 5, 2);