ALTER TABLE instrucoes ADD cancelada TINYINT NOT NULL DEFAULT 0;
ALTER TABLE instrucoes ADD motivo_cancelamento VARCHAR(30);