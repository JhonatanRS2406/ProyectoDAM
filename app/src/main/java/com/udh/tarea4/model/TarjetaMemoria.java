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
    private int intervaloDias;
    private double facilidad;
    private int repeticiones;

    public TarjetaMemoria(int idItem, String terminoDelantero, String significadoDorso, String idiomaDestino, String categoriaMazo, String nivelRequerido, String transcripcionAudio, String ejemploUso) {
        this.idItem = idItem;
        this.terminoDelantero = terminoDelantero;
        this.significadoDorso = significadoDorso;
        this.idiomaDestino = idiomaDestino;
        this.categoriaMazo = categoriaMazo;
        this.nivelRequerido = nivelRequerido;
        this.transcripcionAudio = transcripcionAudio;
        this.ejemploUso = ejemploUso;
        this.intervaloDias = 0;
        this.facilidad = 2.5;
        this.repeticiones = 0;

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

    public int getIntervaloDias() { return intervaloDias; }

    public int getRepeticiones() { return repeticiones; }

    public double getFacilidad() { return facilidad; }

    public void setIntervaloDias(int intervaloDias) { this.intervaloDias = intervaloDias; }

    public void setRepeticiones(int repeticiones) { this.repeticiones = repeticiones; }

    public void setFacilidad(double facilidad) { this.facilidad = facilidad; }
}