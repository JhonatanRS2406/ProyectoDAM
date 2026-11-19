package com.udh.tarea4.model;

public class TarjetaMemoria {

    private final int idItem;
    private final String terminoDelantero;
    private final String significadoDorso;
    private final String idiomaDestino;
    private final String categoriaMazo;
    private final String nivelRequerido;
    private final String transcripcionAudio;
    private final String ejemploUso;

    public TarjetaMemoria(int idItem, String terminoDelantero, String significadoDorso, String idiomaDestino, String categoriaMazo, String nivelRequerido, String transcripcionAudio, String ejemploUso) {
        this.idItem = idItem;
        this.terminoDelantero = terminoDelantero;
        this.significadoDorso = significadoDorso;
        this.idiomaDestino = idiomaDestino;
        this.categoriaMazo = categoriaMazo;
        this.nivelRequerido = nivelRequerido;
        this.transcripcionAudio = transcripcionAudio;
        this.ejemploUso = ejemploUso;
    }

    public int getIdItem() {
        return idItem;
    }

    public String getTerminoDelantero() {
        return terminoDelantero;
    }

    public String getSignificadoDorso() {
        return significadoDorso;
    }

    public String getIdiomaDestino() {
        return idiomaDestino;
    }

    public String getCategoriaMazo() {
        return categoriaMazo;
    }

    public String getNivelRequerido() {
        return nivelRequerido;
    }

    public String getTranscripcionAudio() {
        return transcripcionAudio;
    }

    public String getEjemploUso() {
        return ejemploUso;
    }
}