CREATE TABLE IF NOT EXISTS conselho (
    cons_id INT NOT NULL,
	cons_sigla VARCHAR(10) NOT NULL,
    cons_descricao VARCHAR(255) NOT NULL,
    PRIMARY KEY (cons_id)
);
