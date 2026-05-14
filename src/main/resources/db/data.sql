INSERT INTO marca (nome) VALUES ('Toyota'), ('Honda'), ('Fiat'), ('Volkswagen'), ('Chevrolet');

INSERT INTO modelo (nome, marca_id) VALUES
('Corolla XEi', 1),
('Yaris XL', 1),
('Civic EXL', 2),
('Pulse Drive', 3),
('T-Cross', 4),
('Onix LTZ', 5);

INSERT INTO veiculo (modelo_id, ano_fabricacao, cor, preco, quilometragem, status, tipo) VALUES
(1, 2022, 'Prata', 126900.00, 38500, 'DISPONIVEL', 'SEDAN'),
(3, 2021, 'Preto', 119500.00, 42000, 'RESERVADO', 'SEDAN'),
(4, 2023, 'Branco', 94900.00, 12000, 'DISPONIVEL', 'SUV'),
(5, 2022, 'Azul', 132000.00, 31000, 'VENDIDO', 'SUV'),
(6, 2020, 'Cinza', 73400.00, 67000, 'DISPONIVEL', 'HATCH');
