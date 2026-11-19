package com.udh.tarea4.model;

import java.util.ArrayList;
import java.util.List;

public class MazoDataProvider {

    public static List<TarjetaMemoria> obtenerTarjetasEjemplo() {
        List<TarjetaMemoria> listaTarjetas = new ArrayList<>();

        listaTarjetas.add(new TarjetaMemoria(
                1,
                "Spaced Repetition",
                "Repetición espaciada (técnica cognitiva de repaso por intervalos)",
                "Inglés",
                "Vocabulario Esencial",
                "Intermedio (B1)",
                "/speɪst ˌrep.ɪˈtɪʃ.ən/",
                "Spaced repetition strengthens long-term memory retention."
        ));

        listaTarjetas.add(new TarjetaMemoria(
                2,
                "Knowledge",
                "Conocimiento / Saber adquirido",
                "Inglés",
                "Vocabulario Esencial",
                "Básico (A2)",
                "/ˈnɒl.ɪdʒ/",
                "Sharing knowledge improves the whole engineering team."
        ));

        listaTarjetas.add(new TarjetaMemoria(
                3,
                "Apprentissage",
                "Aprendizaje",
                "Francés",
                "Vocabulario Esencial",
                "Básico (A2)",
                "/a.pʁɑ̃.ti.saʒ/",
                "L'apprentissage d'une langue demande de la constance."
        ));

        listaTarjetas.add(new TarjetaMemoria(
                4,
                "Entwicklung",
                "Desarrollo / Evolución",
                "Alemán",
                "Tecnología e Ingeniería",
                "Intermedio (B2)",
                "/ɛntˈvɪklʊŋ/",
                "Die Entwicklung mobiler Anwendungen erfordert gute Architektur."
        ));

        listaTarjetas.add(new TarjetaMemoria(
                5,
                "Desempenho",
                "Rendimiento / Desempeño",
                "Portugués",
                "Tecnología e Ingeniería",
                "Básico (A2)",
                "/de.zẽ.ˈpe.ɲu/",
                "O aplicativo mostra estatísticas semanais de desempenho."
        ));

        listaTarjetas.add(new TarjetaMemoria(
                6,
                "Kioku (記憶)",
                "Memoria / Recuerdo",
                "Japonés",
                "Vocabulario Esencial",
                "Avanzado (C1)",
                "/ki-o-ku/",
                "Mainichi no fukushū wa kioku o tasukemasu."
        ));

        return listaTarjetas;
    }
}