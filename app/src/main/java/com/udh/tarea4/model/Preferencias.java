package com.udh.tarea4.model;

import android.content.Context;
import android.content.SharedPreferences;

public class Preferencias {

    private static final String PREF_NAME = "Tarea4SrsPrefs";
    private final SharedPreferences prefs;

    public Preferencias(Context context) {
        this.prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void guardarPerfil(String nombre, String correo, int idiomaPos, int nivelId, boolean notificacion) {
        prefs.edit()
                .putString("perfil_nombre", nombre)
                .putString("perfil_correo", correo)
                .putInt("perfil_idioma_pos", idiomaPos)
                .putInt("perfil_nivel_id", nivelId)
                .putBoolean("perfil_notificacion", notificacion)
                .apply();
    }

    public String getNombreEstudiante() { return prefs.getString("perfil_nombre", ""); }
    public String getCorreoEstudiante() { return prefs.getString("perfil_correo", ""); }
    public int getIdiomaPos() { return prefs.getInt("perfil_idioma_pos", 0); }
    public int getNivelId() { return prefs.getInt("perfil_nivel_id", -1); }
    public boolean isNotificacionActiva() { return prefs.getBoolean("perfil_notificacion", true); }

    public void guardarConfiguracionSrs(int metaDiaria, int mazoPos, int dificultadId, String dificultadTexto,
                                        boolean escucha, boolean offline, boolean priorizarVencidas) {
        prefs.edit()
                .putInt("cfg_meta_diaria", metaDiaria)
                .putInt("cfg_mazo_pos", mazoPos)
                .putInt("cfg_dificultad_id", dificultadId)
                .putString("cfg_dificultad_texto", dificultadTexto)
                .putBoolean("cfg_escucha", escucha)
                .putBoolean("cfg_offline", offline)
                .putBoolean("cfg_priorizar_vencidas", priorizarVencidas)
                .apply();
    }

    public int getMetaDiaria() { return prefs.getInt("cfg_meta_diaria", 10); }
    public int getMazoPos() { return prefs.getInt("cfg_mazo_pos", 0); }
    public int getDificultadId() { return prefs.getInt("cfg_dificultad_id", -1); }
    public String getDificultadTexto() { return prefs.getString("cfg_dificultad_texto", "Estándar"); }
    public boolean isEscuchaActiva() { return prefs.getBoolean("cfg_escucha", true); }
    public boolean isOfflineActivo() { return prefs.getBoolean("cfg_offline", false); }
    public boolean isPriorizarVencidas() { return prefs.getBoolean("cfg_priorizar_vencidas", true); }

    public int getRachaDias() { return prefs.getInt("progreso_racha_dias", 1); }
    public int getTarjetasRepasadasHoy() { return prefs.getInt("progreso_repasadas_hoy", 0); }

    public void registrarRepasoCompletado() {
        int repasadas = getTarjetasRepasadasHoy() + 1;
        int racha = getRachaDias();
        if (repasadas == 1) {
            racha += 1;
        }
        prefs.edit()
                .putInt("progreso_repasadas_hoy", repasadas)
                .putInt("progreso_racha_dias", racha)
                .apply();
    }
}