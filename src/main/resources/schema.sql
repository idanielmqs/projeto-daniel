CREATE TABLE IF NOT EXISTS usuarios (
id INTEGER PRIMARY KEY AUTOINCREMENT,
nome TEXT NOT NULL,
cpf TEXT NOT NULL UNIQUE,
email TEXT NOT NULL,
cargo TEXT,
login TEXT NOT NULL UNIQUE,
senha_hash TEXT NOT NULL,
perfil TEXT NOT NULL
);


CREATE TABLE IF NOT EXISTS projetos (
id INTEGER PRIMARY KEY AUTOINCREMENT,
nome TEXT NOT NULL UNIQUE,
descricao TEXT,
data_inicio TEXT NOT NULL,
data_fim_prevista TEXT NOT NULL,
status TEXT NOT NULL,
gerente_id INTEGER NOT NULL
);


-- NOVAS TABELAS
CREATE TABLE IF NOT EXISTS equipes (
id INTEGER PRIMARY KEY AUTOINCREMENT,
nome TEXT NOT NULL UNIQUE,
descricao TEXT
);


CREATE TABLE IF NOT EXISTS equipe_membros (
equipe_id INTEGER NOT NULL,
usuario_id INTEGER NOT NULL,
PRIMARY KEY (equipe_id, usuario_id)
);


CREATE TABLE IF NOT EXISTS equipe_projetos (
equipe_id INTEGER NOT NULL,
projeto_id INTEGER NOT NULL,
PRIMARY KEY (equipe_id, projeto_id)
);


CREATE TABLE IF NOT EXISTS tarefas (
id INTEGER PRIMARY KEY AUTOINCREMENT,
projeto_id INTEGER NOT NULL,
equipe_id INTEGER,
titulo TEXT NOT NULL,
descricao TEXT,
responsavel_id INTEGER NOT NULL,
prazo TEXT,
status TEXT NOT NULL
);