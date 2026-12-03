CREATE TABLE IF NOT EXISTS tarjetas (
    id_item INTEGER PRIMARY KEY AUTOINCREMENT,
    termino_delantero TEXT NOT NULL,
    significado_dorso TEXT NOT NULL,
    idioma_destino TEXT NOT NULL,
    categoria_mazo TEXT NOT NULL,
    nivel_requerido TEXT NOT NULL,
    transcripcion_audio TEXT,
    ejemplo_uso TEXT,
    intervalo_dias INTEGER DEFAULT 0,
    facilidad REAL DEFAULT 2.5,
    repeticiones INTEGER DEFAULT 0
);


INSERT INTO tarjetas (termino_delantero, significado_dorso, idioma_destino, categoria_mazo, nivel_requerido, transcripcion_audio, ejemplo_uso, intervalo_dias, facilidad, repeticiones) VALUES
('Spaced Repetition', 'Repetición espaciada (técnica cognitiva de repaso por intervalos)', 'Inglés', 'Vocabulario Esencial', 'Intermedio (B1)', '/speɪst ˌrep.ɪˈtɪʃ.ən/', 'Spaced repetition strengthens long-term memory retention.', 0, 2.5, 0),
('Knowledge', 'Conocimiento / Saber adquirido', 'Inglés', 'Vocabulario Esencial', 'Básico (A2)', '/ˈnɒl.ɪdʒ/', 'Sharing knowledge improves the whole engineering team.', 0, 2.5, 0),
('Apprentissage', 'Aprendizaje', 'Francés', 'Vocabulario Esencial', 'Básico (A2)', '/a.pʁɑ̃.ti.saʒ/', 'L''apprentissage d''une langue demande de la constance.', 0, 2.5, 0),
('Entwicklung', 'Desarrollo / Evolución', 'Alemán', 'Tecnología e Ingeniería', 'Intermedio (B2)', '/ɛntˈvɪklʊŋ/', 'Die Entwicklung mobiler Anwendungen erfordert gute Architektur.', 0, 2.5, 0),
('Desempenho', 'Rendimiento / Desempeño', 'Portugués', 'Tecnología e Ingeniería', 'Básico (A2)', '/de.zẽ.ˈpe.ɲu/', 'O aplicativo mostra estatísticas semanais de desempenho.', 0, 2.5, 0),
('Kioku (記憶)', 'Memoria / Recuerdo', 'Japonés', 'Vocabulario Esencial', 'Avanzado (C1)', '/ki-o-ku/', 'Mainichi no fukushū wa kioku o tasukemasu.', 0, 2.5, 0);