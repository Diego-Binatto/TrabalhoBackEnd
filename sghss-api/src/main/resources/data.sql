INSERT INTO usuario (id_usuario, username, senha, role, ativo)
VALUES (1, 'admin', '{noop}admin123', 'ADMIN', true)
ON DUPLICATE KEY UPDATE username = username;

-- Usuario perfil MEDICO
INSERT INTO usuario (id_usuario, username, senha, role, ativo)
VALUES (2, 'medico', '{noop}medico123', 'MEDICO', true)
ON DUPLICATE KEY UPDATE username = username;

-- Usuario perfil PACIENTE
INSERT INTO usuario (id_usuario, username, senha, role, ativo)
VALUES (3, 'paciente', '{noop}paciente123', 'PACIENTE', true)
ON DUPLICATE KEY UPDATE username = username;

-- Usuario perfil RECEPCIONISTA
INSERT INTO usuario (id_usuario, username, senha, role, ativo)
VALUES (4, 'recepcionista', '{noop}recep123', 'RECEPCIONISTA', true)
ON DUPLICATE KEY UPDATE username = username;

-- Profissional de saude vinculado (para testar consultas/telemedicina/receitas)
INSERT INTO profissional_saude (id_profissional, nome, especialidade)
VALUES (1, 'Dra. Ana Silva', 'Clinico Geral')
ON DUPLICATE KEY UPDATE nome = VALUES(nome), especialidade = VALUES(especialidade);

-- Paciente exemplo (vinculado ao usuario 'paciente')
INSERT INTO paciente (id_paciente, nome, data_nascimento, cpf, endereco, telefone, email, estado, id_usuario)
VALUES (
    1,
    'Joao Teste',
    '1990-01-01',
    'odjiCgI+FzZhjCfjYpLr8A==',       -- cpf criptografado (AES/ECB/PKCS5Padding, chave sghssSuperChave!)
    'xGmMZgC2YlNAUXtfT7JxXQ==',       -- endereco criptografado
    '0B4TR+nrZD7jkEBFc4DakA==',       -- telefone criptografado
    '2qTIH5ZpAMjkc6+syyZKow==',       -- email criptografado
    'EM_TRIAGEM',
    3
)
ON DUPLICATE KEY UPDATE nome = VALUES(nome), id_usuario = VALUES(id_usuario);

