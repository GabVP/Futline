-- Execute no banco selecionado pela conexão (DB_NAME).

CREATE TABLE campeonatos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ano INT NOT NULL UNIQUE,
    nome VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE estadios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE tecnicos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE times (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL UNIQUE,
    escudo_url TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE jogadores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    posicao VARCHAR(100),
    numero VARCHAR(10),
    time_id INT,
    INDEX idx_jogadores_nome (nome),
    FOREIGN KEY (time_id) REFERENCES times(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE partidas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    campeonato_id INT NOT NULL,
    rodada INT NOT NULL,
    data_partida DATE,
    hora_partida TIME,
    time_mandante_id INT NOT NULL,
    time_visitante_id INT NOT NULL,
    tecnico_mandante_id INT,
    tecnico_visitante_id INT,
    estadio_id INT,
    gols_mandante INT DEFAULT 0,
    gols_visitante INT DEFAULT 0,
    formacao_mandante VARCHAR(50),
    formacao_visitante VARCHAR(50),
    FOREIGN KEY (campeonato_id) REFERENCES campeonatos(id),
    FOREIGN KEY (time_mandante_id) REFERENCES times(id),
    FOREIGN KEY (time_visitante_id) REFERENCES times(id),
    FOREIGN KEY (tecnico_mandante_id) REFERENCES tecnicos(id),
    FOREIGN KEY (tecnico_visitante_id) REFERENCES tecnicos(id),
    FOREIGN KEY (estadio_id) REFERENCES estadios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE eventos_gol (
    id INT AUTO_INCREMENT PRIMARY KEY,
    partida_id INT NOT NULL,
    jogador_id INT,
    time_id INT NOT NULL,
    minuto_gol VARCHAR(20),
    tipo_gol VARCHAR(50) DEFAULT 'Normal',
    FOREIGN KEY (partida_id) REFERENCES partidas(id),
    FOREIGN KEY (jogador_id) REFERENCES jogadores(id),
    FOREIGN KEY (time_id) REFERENCES times(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE eventos_cartao (
    id INT AUTO_INCREMENT PRIMARY KEY,
    partida_id INT NOT NULL,
    jogador_id INT NOT NULL,
    time_id INT NOT NULL,
    tipo_cartao VARCHAR(20) NOT NULL,
    minuto_cartao VARCHAR(20),
    FOREIGN KEY (partida_id) REFERENCES partidas(id),
    FOREIGN KEY (jogador_id) REFERENCES jogadores(id),
    FOREIGN KEY (time_id) REFERENCES times(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE estatisticas_partida (
    id INT AUTO_INCREMENT PRIMARY KEY,
    partida_id INT NOT NULL UNIQUE,
    chutes_mandante INT,
    chutes_visitante INT,
    chutes_a_gol_mandante INT,
    chutes_a_gol_visitante INT,
    posse_bola_mandante_pct INT,
    posse_bola_visitante_pct INT,
    passes_mandante INT,
    passes_visitante INT,
    precisao_passe_mandante_pct INT,
    precisao_passe_visitante_pct INT,
    faltas_mandante INT,
    faltas_visitante INT,
    impedimentos_mandante INT,
    impedimentos_visitante INT,
    escanteios_mandante INT,
    escanteios_visitante INT,
    FOREIGN KEY (partida_id) REFERENCES partidas(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
