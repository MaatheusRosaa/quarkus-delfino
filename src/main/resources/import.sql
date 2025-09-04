-- Categorias
INSERT INTO Categoria (nome) VALUES
                                 ('Bebidas'),
                                 ('Alimentos'),
                                 ('Higiene'),
                                 ('Limpeza'),
                                 ('Eletrônicos'),
                                 ('Roupas'),
                                 ('Livros'),
                                 ('Brinquedos'),
                                 ('Esportes'),
                                 ('Acessórios');

-- Fabricantes
INSERT INTO Fabricante (nome) VALUES
                                  ('Coca-Cola'),
                                  ('Nestlé'),
                                  ('Unilever'),
                                  ('Samsung'),
                                  ('Nike'),
                                  ('Adidas'),
                                  ('Sony'),
                                  ('Dell'),
                                  ('Faber-Castell'),
                                  ('Apple');

-- Clientes
INSERT INTO Cliente (nome, cpf) VALUES
                                    ('João Silva', '11111111111'),
                                    ('Maria Souza', '22222222222'),
                                    ('Carlos Pereira', '33333333333'),
                                    ('Ana Oliveira', '44444444444'),
                                    ('Lucas Santos', '55555555555'),
                                    ('Fernanda Lima', '66666666666'),
                                    ('Rafael Gomes', '77777777777'),
                                    ('Patrícia Rocha', '88888888888'),
                                    ('Marcos Costa', '99999999999'),
                                    ('Juliana Almeida', '10101010101');

-- Funcionários
INSERT INTO Funcionario (nome, cpf) VALUES
                                        ('Pedro Martins', '12312312312'),
                                        ('Camila Torres', '23423423423'),
                                        ('Felipe Ramos', '34534534534'),
                                        ('Larissa Moura', '45645645645'),
                                        ('Ricardo Melo', '56756756756'),
                                        ('Tatiane Duarte', '67867867867'),
                                        ('André Ferreira', '78978978978'),
                                        ('Mariana Pires', '89089089089'),
                                        ('Diego Barbosa', '90190190190'),
                                        ('Bianca Carvalho', '12121212121');

-- Produtos (já usando os IDs que o MySQL vai gerar para categoria e fabricante)
INSERT INTO Produto (nome, preco, quantidade, validade, categoria_id, fabricante_id) VALUES
                                                                                         ('Refrigerante 2L', 8.50, 100, '2025-12-31', 1, 1),
                                                                                         ('Chocolate 100g', 5.00, 200, '2025-10-15', 2, 2),
                                                                                         ('Sabonete 90g', 2.50, 150, '2026-01-20', 3, 3),
                                                                                         ('Detergente 500ml', 3.20, 180, '2026-02-01', 4, 3),
                                                                                         ('Smartphone Galaxy', 1500.00, 50, NULL, 5, 4),
                                                                                         ('Tênis Esportivo', 250.00, 80, NULL, 9, 5),
                                                                                         ('Camiseta Algodão', 40.00, 120, NULL, 6, 6),
                                                                                         ('Fone Bluetooth', 300.00, 60, NULL, 5, 7),
                                                                                         ('Notebook Inspiron', 3500.00, 40, NULL, 5, 8),
                                                                                         ('Lápis Preto', 1.20, 500, NULL, 7, 9);

-- Vendas
INSERT INTO Venda (horario, valorTotal, quantidadeTotal, cliente_id, funcionario_id) VALUES
                                                                                         ('2025-09-01 10:30:00', 16.00, 2, 1, 1),
                                                                                         ('2025-09-01 11:00:00', 300.00, 1, 2, 2),
                                                                                         ('2025-09-01 12:15:00', 5.00, 1, 3, 3),
                                                                                         ('2025-09-01 13:20:00', 1500.00, 1, 4, 4),
                                                                                         ('2025-09-01 14:05:00', 500.00, 2, 5, 5),
                                                                                         ('2025-09-01 15:40:00', 250.00, 1, 6, 6),
                                                                                         ('2025-09-01 16:10:00', 80.00, 2, 7, 7),
                                                                                         ('2025-09-01 17:00:00', 300.00, 1, 8, 8),
                                                                                         ('2025-09-01 18:25:00', 3500.00, 1, 9, 9),
                                                                                         ('2025-09-01 19:10:00', 12.00, 10, 10, 10);

-- Itens da Venda
INSERT INTO ItemVenda (valorParcial, quantidadeParcial, produto_id, venda_id) VALUES
                                                                                  (8.50, 1, 1, 1),
                                                                                  (7.50, 1, 2, 1),
                                                                                  (5.00, 1, 2, 3),
                                                                                  (1500.00, 1, 5, 4),
                                                                                  (500.00, 2, 6, 5),
                                                                                  (250.00, 1, 6, 6),
                                                                                  (80.00, 2, 7, 7),
                                                                                  (300.00, 1, 8, 8),
                                                                                  (3500.00, 1, 9, 9),
                                                                                  (12.00, 10, 10, 10);
