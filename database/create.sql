CREATE TABLE ocupacao (
    cbo_id BIGINT(20) NOT NULL AUTO_INCREMENT,
    cbo_descricao VARCHAR(255) NOT NULL,
    PRIMARY KEY (cbo_id)
);

CREATE TABLE conselho (
    cons_id BIGINT(20) AUTO_INCREMENT,
	cons_sigla VARCHAR(10) NOT NULL,
    cons_descricao VARCHAR(255) NOT NULL,
    PRIMARY KEY (cons_id)
);

CREATE TABLE medicamento (
    rem_id BIGINT(20) AUTO_INCREMENT,
	rem_nome_generico VARCHAR(400) NOT NULL,
    rem_nome_fabrica VARCHAR(400) NOT NULL,
    rem_fabricante VARCHAR(255) NOT NULL,
    rem_ativo TINYINT(1) DEFAULT 1,
    PRIMARY KEY (rem_id)
);

CREATE TABLE endereco (
    end_id BIGINT(20) AUTO_INCREMENT,
	end_logradouro VARCHAR(255),
	end_cep VARCHAR(9),
	end_complemento VARCHAR(255),
	end_numero VARCHAR(10),
	end_bairro VARCHAR(150),
	end_cidade VARCHAR(150),
	end_estado VARCHAR(2),
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (end_id)
);

CREATE TABLE pessoa (
    pes_id BIGINT(20) AUTO_INCREMENT,
    pes_nome VARCHAR(150) NOT NULL,
    pes_email VARCHAR(100) NOT NULL,
    pes_observacao VARCHAR(255),
    pes_cpf VARCHAR(11) ,
	pes_tel_residencial VARCHAR(11),
	pes_tel_celular VARCHAR(11),
	pes_tel_trabalho VARCHAR(11),
    pes_dtnasc DATE NOT NULL,
	end_id BIGINT(20),
	pes_ativo TINYINT(1) default 1,
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (pes_id),
	FOREIGN KEY fk_endereco(end_id) REFERENCES endereco(end_id)
);

CREATE TABLE medico (
	pes_id BIGINT(20) NOT NULL, 
    cons_id BIGINT(20) NOT NULL,
    cbo_id BIGINT(20) NOT NULL,
	med_registro VARCHAR(20) NOT NULL,
    PRIMARY KEY (pes_id),
	FOREIGN KEY fk_med_pessoa(pes_id) REFERENCES pessoa(pes_id),
	FOREIGN KEY fk_med_conselho(cons_id) REFERENCES conselho(cons_id),
	FOREIGN KEY fk_med_ocupacao(cbo_id) REFERENCES ocupacao(cbo_id)
);

CREATE TABLE paciente (
	pes_id BIGINT(20) NOT NULL, 
    pac_convenio VARCHAR(150),
	pac_data_expiracao_convenio DATE,
    PRIMARY KEY (pes_id),
	FOREIGN KEY fk_pac_pessoa(pes_id) REFERENCES pessoa(pes_id)
);

CREATE TABLE users ( 
    user_id BIGINT(20) AUTO_INCREMENT,
    user_username VARCHAR(150) NOT NULL,
    user_password VARCHAR(150) NOT NULL,
    pes_id BIGINT(20),
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (user_id),
	FOREIGN KEY fk_user_pessoa(pes_id) REFERENCES pessoa(pes_id)
);

CREATE TABLE roles (
    role_id BIGINT(20) AUTO_INCREMENT,
    role_name VARCHAR(100) NOT NULL,
    PRIMARY KEY (role_id)
);

CREATE TABLE user_roles (
    user_id BIGINT(20) NOT NULL,
	role_id BIGINT(20) NOT NULL,
    PRIMARY KEY (user_id, role_id),
	FOREIGN KEY fk_userrl_user(user_id) REFERENCES users(user_id),
	FOREIGN KEY fk_userrl_role(role_id) REFERENCES roles(role_id)
);

CREATE TABLE reserva ( 
    res_id BIGINT(20) AUTO_INCREMENT,
	res_bloqueio TINYINT(1),
	res_titulo VARCHAR(150),
	med_id BIGINT(20),
	pac_id BIGINT(20),
	cons_id BIGINT(20),
    res_tipo VARCHAR(150),
    res_descricao VARCHAR(250),
	res_data_inicio DATETIME,
	res_data_termino DATETIME,
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (res_id),
	FOREIGN KEY fk_res_paciente(pac_id) REFERENCES paciente(pes_id),
	FOREIGN KEY fk_res_medico(med_id) REFERENCES medico(pes_id)
);

CREATE TABLE consulta ( 
    cons_id BIGINT(20) AUTO_INCREMENT,
	res_id BIGINT(20) NOT NULL, 
	cons_sintomas TEXT,
	cons_motivo_consulta TEXT,
	cons_consideracoes_gerais TEXT,
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (cons_id),
	FOREIGN KEY fk_cons_reserva(res_id) REFERENCES reserva(res_id)
);

CREATE TABLE anamnese ( 
    ana_id BIGINT(20) AUTO_INCREMENT,
	pac_id BIGINT(20) NOT NULL,
	med_id BIGINT(20) NOT NULL,
	ana_tratamento_dois_anos TEXT,
	ana_medicamentos TEXT,
	ana_doente_frequente TINYINT(1),
	ana_alergias TEXT,
	ana_problemas_cardiacos TEXT,
	ana_marcapasso TINYINT(1),
    ana_pressao VARCHAR(20),	
	ana_quadro_hemorragico TEXT,
	ana_disfuncao_hormonal TEXT,
	ana_doenca_congenita TEXT,
	ana_convulsoes TINYINT(1),
	ana_hepatite TEXT,
	ana_dor_cabeca_frequente VARCHAR(20),
	ana_cigarros TINYINT(1),
	ana_alguma_droga TEXT,
	ana_herpes TEXT,
	ana_diabetes TINYINT(1),
	ana_febre_reumatica TEXT,
	ana_asma TEXT,
	ana_cancer TEXT,
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (ana_id),
	FOREIGN KEY fk_ana_medico(med_id) REFERENCES medico(pes_id),
	FOREIGN KEY fk_ana_paciente(pac_id) REFERENCES paciente(pes_id)
);

CREATE TABLE prescricao ( 
    pres_id BIGINT(20) AUTO_INCREMENT,
	cons_id BIGINT(20) NOT NULL, 
	pres_descricao VARCHAR(250),
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (pres_id),
	FOREIGN KEY fk_pres_consulta(cons_id) REFERENCES consulta(cons_id)
);

CREATE TABLE prescricao_item ( 
    prei_id BIGINT(20) AUTO_INCREMENT,
	pres_id BIGINT(20) NOT NULL, 
	rem_id BIGINT(20) NOT NULL,
	prei_unidade VARCHAR(100),
	prei_posologia VARCHAR(100),
	prei_quantidade INT(2),
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (prei_id),
	FOREIGN KEY fk_prei_prescricao(pres_id) REFERENCES prescricao(pres_id),
	FOREIGN KEY fk_prei_medicamento(rem_id) REFERENCES medicamento(rem_id)
);

CREATE TABLE recepcionista (
	pes_id BIGINT(20) NOT NULL, 
    PRIMARY KEY (pes_id),
	FOREIGN KEY fk_rec_pessoa(pes_id) REFERENCES pessoa(pes_id)
);

CREATE TABLE administrador (
	pes_id BIGINT(20) NOT NULL, 
    PRIMARY KEY (pes_id),
	FOREIGN KEY fk_admin_pessoa(pes_id) REFERENCES pessoa(pes_id)
);

CREATE TABLE exame (
    exa_id BIGINT(20) NOT NULL AUTO_INCREMENT,
	exa_codigo VARCHAR(50) NOT NULL,
    exa_descricao VARCHAR(255) NOT NULL,
    PRIMARY KEY (exa_id)
);

CREATE TABLE requisicao_exame ( 
    rex_id BIGINT(20) AUTO_INCREMENT,
	cons_id BIGINT(20) NOT NULL, 
	data_criacao DATETIME,
	data_ultima_alteracao DATETIME,
    PRIMARY KEY (rex_id),
	FOREIGN KEY fk_rex_consulta(cons_id) REFERENCES consulta(cons_id)
);

CREATE TABLE requisicao_exame_item ( 
    rexi_id BIGINT(20) AUTO_INCREMENT,
	rex_id BIGINT(20) NOT NULL, 
	exa_id BIGINT(20) NOT NULL,
	rexi_laudo TEXT,
    PRIMARY KEY (rexi_id),
	FOREIGN KEY fk_rexi_requisicao(rex_id) REFERENCES requisicao_exame(rex_id),
	FOREIGN KEY fk_rexi_exame(exa_id) REFERENCES exame(exa_id)
);

CREATE TABLE PROCEDIMENTO (
	PROC_ID BIGINT(20) NOT NULL, 
    PROC_DESCRICAO VARCHAR(500),
    PRIMARY KEY (PROC_ID)
);