-- StockTools — DDL MySQL 8
-- Wesley: rodar este script no MySQL antes de subir com perfil prod

CREATE DATABASE IF NOT EXISTS stocktools
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE stocktools;

CREATE TABLE IF NOT EXISTS categorias (
  id        BIGINT       NOT NULL AUTO_INCREMENT,
  nome      VARCHAR(100) NOT NULL,
  descricao TEXT,
  ativo     BOOLEAN      NOT NULL DEFAULT TRUE,
  CONSTRAINT pk_categorias PRIMARY KEY (id),
  CONSTRAINT uq_categorias_nome UNIQUE (nome)
);

CREATE TABLE IF NOT EXISTS fornecedores (
  id    BIGINT       NOT NULL AUTO_INCREMENT,
  nome  VARCHAR(150) NOT NULL,
  cnpj  VARCHAR(18)  UNIQUE,
  email VARCHAR(150),
  ativo BOOLEAN      NOT NULL DEFAULT TRUE,
  CONSTRAINT pk_fornecedores PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS ferramentas (
  id                    BIGINT       NOT NULL AUTO_INCREMENT,
  nome                  VARCHAR(150) NOT NULL,
  codigo_patrimonial    VARCHAR(50)  NOT NULL UNIQUE,
  quantidade_total      INT          NOT NULL DEFAULT 0,
  quantidade_disponivel INT          NOT NULL DEFAULT 0,
  quantidade_minima     INT          NOT NULL DEFAULT 0,
  localizacao           VARCHAR(100),
  ativo                 BOOLEAN      NOT NULL DEFAULT TRUE,
  data_cadastro         DATE         NOT NULL,
  categoria_id          BIGINT,
  fornecedor_id         BIGINT,
  CONSTRAINT pk_ferramentas PRIMARY KEY (id),
  CONSTRAINT fk_ferr_categoria  FOREIGN KEY (categoria_id)  REFERENCES categorias(id),
  CONSTRAINT fk_ferr_fornecedor FOREIGN KEY (fornecedor_id) REFERENCES fornecedores(id)
);

CREATE TABLE IF NOT EXISTS responsaveis (
  id        BIGINT       NOT NULL AUTO_INCREMENT,
  nome      VARCHAR(150) NOT NULL,
  matricula VARCHAR(50)  UNIQUE,
  email     VARCHAR(150),
  setor     VARCHAR(100),
  ativo     BOOLEAN      NOT NULL DEFAULT TRUE,
  CONSTRAINT pk_responsaveis PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS operadores (
  id     BIGINT       NOT NULL AUTO_INCREMENT,
  nome   VARCHAR(150) NOT NULL,
  login  VARCHAR(100) NOT NULL UNIQUE,
  senha  VARCHAR(255) NOT NULL,
  perfil VARCHAR(20)  NOT NULL CHECK (perfil IN ('ADMIN','OPERADOR')),
  ativo  BOOLEAN      NOT NULL DEFAULT TRUE,
  CONSTRAINT pk_operadores PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS emprestimos (
  id                      BIGINT      NOT NULL AUTO_INCREMENT,
  responsavel_id          BIGINT      NOT NULL,
  operador_id             BIGINT,
  status                  VARCHAR(20) NOT NULL DEFAULT 'ATIVO'
    CHECK (status IN ('ATIVO','DEVOLVIDO','ATRASADO','CANCELADO')),
  data_emprestimo         DATE        NOT NULL,
  data_prevista_devolucao DATE        NOT NULL,
  data_devolucao          DATE,
  observacoes             TEXT,
  CONSTRAINT pk_emprestimos PRIMARY KEY (id),
  CONSTRAINT fk_emp_responsavel FOREIGN KEY (responsavel_id) REFERENCES responsaveis(id),
  CONSTRAINT fk_emp_operador    FOREIGN KEY (operador_id)    REFERENCES operadores(id)
);

CREATE TABLE IF NOT EXISTS itens_emprestimo (
  id            BIGINT  NOT NULL AUTO_INCREMENT,
  emprestimo_id BIGINT  NOT NULL,
  ferramenta_id BIGINT  NOT NULL,
  quantidade    INT     NOT NULL,
  devolvido     BOOLEAN NOT NULL DEFAULT FALSE,
  observacoes   TEXT,
  CONSTRAINT pk_itens PRIMARY KEY (id),
  CONSTRAINT fk_item_emp  FOREIGN KEY (emprestimo_id) REFERENCES emprestimos(id) ON DELETE CASCADE,
  CONSTRAINT fk_item_ferr FOREIGN KEY (ferramenta_id) REFERENCES ferramentas(id)
);

CREATE TABLE IF NOT EXISTS movimentacoes (
  id            BIGINT      NOT NULL AUTO_INCREMENT,
  ferramenta_id BIGINT      NOT NULL,
  operador_id   BIGINT,
  tipo          VARCHAR(20) NOT NULL CHECK (tipo IN ('ENTRADA','SAIDA')),
  quantidade    INT         NOT NULL,
  motivo        TEXT        NOT NULL,
  data_hora     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT pk_movimentacoes PRIMARY KEY (id),
  CONSTRAINT fk_mov_ferramenta FOREIGN KEY (ferramenta_id) REFERENCES ferramentas(id)
);
