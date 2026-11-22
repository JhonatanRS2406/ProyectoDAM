package com.udh.tarea4.controller;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.tarea4.R;
import com.udh.tarea4.model.DatabaseHelper;
import com.udh.tarea4.model.Preferencias;

public class EstadisticasActivity extends AppCompatActivity {

    private TextView tvEstTotal;
    private TextView tvEstNuevas;
    private TextView tvEstAprendizaje;
    private TextView tvEstDominadas;
    private TextView tvEstRacha;
    private TextView tvEstPorcentaje;
    private ProgressBar pbEstDominio;

    private DatabaseHelper dbHelper;
    private Preferencias prefsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estadisticas);

        dbHelper = new DatabaseHelper(this);
        prefsManager = new Preferencias(this);

        tvEstTotal = findViewById(R.id.tvEstTotal);
        tvEstNuevas = findViewById(R.id.tvEstNuevas);
        tvEstAprendizaje = findViewById(R.id.tvEstAprendizaje);
        tvEstDominadas = findViewById(R.id.tvEstDominadas);
        tvEstRacha = findViewById(R.id.tvEstRacha);
        tvEstPorcentaje = findViewById(R.id.tvEstPorcentaje);
        pbEstDominio = findViewById(R.id.pbEstDominio);

        calcularEstadisticas();
    }

    private void calcularEstadisticas() {
        int total = dbHelper.contarTarjetas();
        int nuevas = dbHelper.contarTarjetasNuevas();
        int dominadas = dbHelper.contarTarjetasDominadas();
        int enAprendizaje = total - nuevas - dominadas;

        if (enAprendizaje < 0) {
            enAprendizaje = 0;
        }

        int porcentaje = 0;
        if (total > 0) {
            porcentaje = (dominadas * 100) / total;
        }

        tvEstTotal.setText(total + " tarjetas");
        tvEstNuevas.setText(nuevas + " tarjetas");
        tvEstAprendizaje.setText(enAprendizaje + " tarjetas");
        tvEstDominadas.setText(dominadas + " tarjetas");
        tvEstRacha.setText(prefsManager.getRachaDias() + " días seguidos");

        pbEstDominio.setProgress(porcentaje);
        tvEstPorcentaje.setText(porcentaje + "% completado");
    }
}