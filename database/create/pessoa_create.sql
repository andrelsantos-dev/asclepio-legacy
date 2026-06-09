CREATE TABLE IF NOT EXISTS pessoa (
    pes_id INT NOT NULL,
    pes_nome VARCHAR(150) NOT NULL,
    pes_email VARCHAR(100) NOT NULL,
    pes_sexo VARCHAR(1) NOT NULL,
    pes_observacao VARCHAR(255),
    pes_cpf VARCHAR(11) NOT NULL,
	pes_tel_residencial VARCHAR(11),
	pes_tel_celular VARCHAR(11),
	pes_tel_trabalho VARCHAR(11),
    pes_dtnasc DATE NOT NULL,
	end_id INT NOT NULL,
    PRIMARY KEY (pes_id),
	FOREIGN KEY fk_endereco(end_id) REFERENCES endereco(end_id)
);
