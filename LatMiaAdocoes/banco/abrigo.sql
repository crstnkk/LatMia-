-- Login de teste: admin / admin123 (a senha é guardada como hash SHA-256)

DROP TABLE IF EXISTS ficha_tecnica;
DROP TABLE IF EXISTS animal;
DROP TABLE IF EXISTS adocao;
DROP TABLE IF EXISTS adotante;
DROP TABLE IF EXISTS funcionario;
DROP TABLE IF EXISTS raca;
DROP TABLE IF EXISTS especie;

CREATE TABLE especie (
    id   INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL UNIQUE
);

CREATE TABLE raca (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    nome       TEXT NOT NULL,
    id_especie INTEGER NOT NULL REFERENCES especie(id),
    UNIQUE (nome, id_especie)
);

CREATE TABLE funcionario (
    cpf             TEXT PRIMARY KEY,
    nome            TEXT NOT NULL,
    telefone        TEXT,
    data_nascimento TEXT,
    login           TEXT NOT NULL UNIQUE,
    senha_hash      TEXT NOT NULL
);

CREATE TABLE adotante (
    cpf             TEXT PRIMARY KEY,
    nome            TEXT NOT NULL,
    telefone        TEXT,
    data_nascimento TEXT NOT NULL,
    endereco        TEXT,
    tipo_moradia    TEXT NOT NULL CHECK (tipo_moradia IN ('CASA', 'APARTAMENTO'))
);

CREATE TABLE adocao (
    id           INTEGER PRIMARY KEY AUTOINCREMENT,
    data_adocao  TEXT NOT NULL,
    cpf_adotante TEXT NOT NULL REFERENCES adotante(cpf)
);

CREATE TABLE animal (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    nome        TEXT NOT NULL,
    status      TEXT NOT NULL,
    genero      TEXT,
    porte       TEXT,
    peso        REAL,
    idade       INTEGER,
    descricao   TEXT,
    pedigree    INTEGER NOT NULL DEFAULT 0,
    localizacao TEXT,
    id_raca     INTEGER NOT NULL REFERENCES raca(id),
    id_adocao   INTEGER REFERENCES adocao(id)
);

CREATE TABLE ficha_tecnica (
    id                INTEGER PRIMARY KEY AUTOINCREMENT,
    id_animal         INTEGER NOT NULL UNIQUE REFERENCES animal(id),
    origem            TEXT,
    data_entrada      TEXT NOT NULL,
    data_saida        TEXT,
    custo_veterinario REAL NOT NULL DEFAULT 0,
    cpf_funcionario   TEXT REFERENCES funcionario(cpf)
);

-- ===== DADOS PADRÃO =====

INSERT INTO especie (nome) VALUES ('Cachorro'), ('Gato');

INSERT INTO raca (nome, id_especie) VALUES
    ('Labrador', 1), ('Poodle', 1), ('SRD', 1),
    ('Siamês', 2), ('Persa', 2), ('SRD', 2);

INSERT INTO funcionario (cpf, nome, telefone, data_nascimento, login, senha_hash) VALUES
    ('52998224725', 'Administrador', '47999999999', '1990-01-01', 'twingo',
     '6253fa3115ce66e4fe4380c4749e04d04517d8508844351339e26daed5386247');

INSERT INTO adotante (cpf, nome, telefone, data_nascimento, endereco, tipo_moradia) VALUES
    ('08301661305', 'Ana Souza',   '47988881111', '1990-04-12', 'Rua das Flores, 120',        'CASA'),
    ('18609139034', 'Carlos Lima', '47988882222', '1985-09-30', 'Av. Central, 45, apto 302',  'APARTAMENTO'),
    ('99603082430', 'Marina Reis', '47988883333', '2000-01-25', 'Rua do Sol, 8',              'CASA');

INSERT INTO adocao (data_adocao, cpf_adotante) VALUES
    ('2026-08-20', '08301661305'),
    ('2026-09-12', '18609139034'),
    ('2026-11-05', '99603082430');

INSERT INTO animal (nome, status, genero, porte, peso, idade, descricao, pedigree, localizacao, id_raca, id_adocao) VALUES
    ('Rex',    'DISPONIVEL', 'Macho', 'Grande',  28.5, 3, 'Dócil e brincalhão.',        1, 'Canil 1', 1, NULL),
    ('Mia',    'DISPONIVEL', 'Fêmea', 'Pequeno',  4.2, 2, 'Calma, gosta de colo.',      1, 'Gatil 2', 4, NULL),
    ('Thor',   'ADOTADO',    'Macho', 'Médio',   15.0, 4, 'Ativo e leal.',              0, 'Canil 2', 3, 1),
    ('Luna',   'ADOTADO',    'Fêmea', 'Pequeno',  6.1, 5, 'Tranquila com crianças.',    1, 'Canil 3', 2, 2),
    ('Bidu',   'DISPONIVEL', 'Macho', 'Pequeno',  8.0, 1, 'Filhote curioso.',           0, 'Canil 3', 3, NULL),
    ('Nina',   'ADOTADO',    'Fêmea', 'Pequeno',  3.5, 1, 'Muito sociável.',            0, 'Gatil 1', 6, 2),
    ('Mel',    'DISPONIVEL', 'Fêmea', 'Pequeno',  5.4, 2, 'Carinhosa.',                 1, 'Canil 3', 2, NULL),
    ('Simba',  'ADOTADO',    'Macho', 'Médio',    5.0, 3, 'Independente.',              1, 'Gatil 2', 5, 3),
    ('Zeca',   'DISPONIVEL', 'Macho', 'Grande',  30.2, 6, 'Calmo, ótimo guardião.',     1, 'Canil 1', 1, NULL),
    ('Pipoca', 'DISPONIVEL', 'Fêmea', 'Pequeno',  3.0, 1, 'Brincalhona.',               0, 'Gatil 1', 6, NULL),
    ('Bolt',   'DISPONIVEL', 'Macho', 'Médio',   14.0, 2, 'Cheio de energia.',          0, 'Canil 2', 3, NULL),
    ('Cacau',  'INATIVO',    'Fêmea', 'Pequeno',  4.0, 4, 'Cadastro inativado.',        1, 'Gatil 2', 4, NULL);

INSERT INTO ficha_tecnica (id_animal, origem, data_entrada, data_saida, custo_veterinario, cpf_funcionario) VALUES
    (1,  'Resgate',         '2026-06-10', NULL,          320.00, '52998224725'),
    (2,  'Entrega do dono', '2026-07-02', NULL,          180.00, '52998224725'),
    (3,  'Resgate',         '2026-06-15', '2026-08-20',  450.00, '52998224725'),
    (4,  'Prefeitura',      '2026-07-05', '2026-09-12',  210.00, '52998224725'),
    (5,  'Resgate',         '2026-08-01', NULL,           95.50, '52998224725'),
    (6,  'Entrega do dono', '2026-08-10', '2026-09-12',   60.00, '52998224725'),
    (7,  'Entrega do dono', '2026-09-03', NULL,          120.00, '52998224725'),
    (8,  'Resgate',         '2026-09-20', '2026-11-05',  380.00, '52998224725'),
    (9,  'Prefeitura',      '2026-10-08', NULL,          260.00, '52998224725'),
    (10, 'Resgate',         '2026-10-22', NULL,           70.00, '52998224725'),
    (11, 'Resgate',         '2026-11-12', NULL,          140.00, '52998224725'),
    (12, 'Entrega do dono', '2026-11-18', NULL,            0.00, '52998224725');