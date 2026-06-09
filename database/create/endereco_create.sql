CREATE TABLE IF NOT EXISTS endereco (
    end_id INT NOT NULL,
	end_complemento VARCHAR(255) NOT NULL,
	tplg_id VARCHAR(255) NOT NULL,
    end_cep VARCHAR(255) NOT NULL,
    PRIMARY KEY (cons_id)
);
