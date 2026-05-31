-- StockTools — Dados de teste
-- Wesley: rodar após o schema.sql

USE stocktools;

INSERT INTO categorias (nome, descricao) VALUES
  ('Mecânica',  'Ferramentas mecânicas: chaves, alicates, martelos'),
  ('Elétrica',  'Ferramentas elétricas: multímetros, cabos, equipamentos');

INSERT INTO fornecedores (nome, cnpj, email) VALUES
  ('Ferragens São Paulo', '12.345.678/0001-90', 'contato@ferragenssp.com'),
  ('Eletro Suprimentos',  '98.765.432/0001-10', 'vendas@eletrosup.com');

INSERT INTO ferramentas (nome, codigo_patrimonial, quantidade_total, quantidade_disponivel, quantidade_minima, localizacao, data_cadastro, categoria_id, fornecedor_id) VALUES
  ('Chave de Fenda Phillips #2', 'PAT-001', 10, 10, 2, 'Prateleira A1', CURDATE(), 1, 1),
  ('Alicate Universal 8"',       'PAT-002',  5,  5, 1, 'Prateleira A2', CURDATE(), 1, 1),
  ('Multímetro Digital',         'PAT-003',  3,  3, 1, 'Prateleira B1', CURDATE(), 2, 2);

INSERT INTO operadores (nome, login, senha, perfil) VALUES
  -- senha: admin123 (BCrypt — gerar hash real antes de usar em prod)
  ('Admin Sistema', 'admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN'),
  ('Operador 1',    'op1',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'OPERADOR');

INSERT INTO responsaveis (nome, matricula, email, setor) VALUES
  ('Carlos Silva',  'MAT-001', 'carlos@empresa.com',  'Manutenção'),
  ('Ana Oliveira',  'MAT-002', 'ana@empresa.com',     'Elétrica');
