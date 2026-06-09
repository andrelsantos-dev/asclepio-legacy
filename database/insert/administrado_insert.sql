INSERT INTO pessoa (pes_nome, pes_email, pes_cpf, pes_tel_celular, pes_dtnasc, data_criacao, data_ultima_alteracao) VALUES
('Administrador Generico', 'administrador@email.com.br', '00000000000', '81912341234', STR_TO_DATE('29/04/1987', '%d/%m/%Y'), SYSDATE(), SYSDATE());

INSERT INTO users (user_username, pes_id, user_password, data_criacao, data_ultima_alteracao) VALUES
('admin',
(SELECT MAX(pes_id) FROM pessoa WHERE pes_cpf LIKE '00000000000'),
'$2a$10$WZLxT3gmiZqp4kuR0aNsvuIhUSuLA.UIh72qTTRcHzZccHbUjefqS',
SYSDATE(),
SYSDATE()); -- CORRIGIDO: Removido o "pes" que estava quebrando o script

INSERT INTO user_roles (user_id, role_id) VALUES
(
    (SELECT MAX(user_id) FROM users WHERE user_username LIKE 'admin'),
    (SELECT MAX(role_id) FROM roles WHERE role_name LIKE 'ROLE_ADMIN')
);

COMMIT;