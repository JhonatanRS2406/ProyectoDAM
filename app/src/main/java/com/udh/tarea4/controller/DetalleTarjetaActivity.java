package com.udh.tarea4.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.tarea4.R;
import com.udh.tarea4.model.DatabaseHelper;
import com.udh.tarea4.model.MotorSrs;
import com.udh.tarea4.model.Preferencias;

public class DetalleTarjetaActivity extends AppCompatActivity {

    private TextView tvDetalleMeta;
    private TextView tvDetalleTermino;
    private TextView tvDetalleTranscripcion;
    private TextView tvDetalleSignificado;
    private TextView tvDetalleEjemplo;
    private Button btnReproducirAudio;
    private Button btnVoltearTarjeta;
    private Button btnSrsOtraVez;
    private Button btnSrsDificil;
    private Button btnSrsBien;
    private Button btnSrsFacil;
    private int idItem;
    private String significadoDorso;
    private String ejemploUso;
    private int intervaloActual;
    private int repeticionesActuales;
    private boolean reversoVisible = false;
    private DatabaseHelper dbHelper;
    private Preferencias prefsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarjeta);

        dbHelper = new DatabaseHelper(this);
        prefsManager = new Preferencias(this);

        tvDetalleMeta = findViewById(R.id.tvDetalleMeta);
        tvDetalleTermino = findViewById(R.id.tvDetalleTermino);
        tvDetalleTranscripcion = findViewById(R.id.tvDetalleTranscripcion);
        tvDetalleSignificado = findViewById(R.id.tvDetalleSignificado);
        tvDetalleEjemplo = findViewById(R.id.tvDetalleEjemplo);
        btnReproducirAudio = findViewById(R.id.btnReproducirAudio);
        btnVoltearTarjeta = findViewById(R.id.btnVoltearTarjeta);
        btnSrsOtraVez = findViewById(R.id.btnSrsOtraVez);
        btnSrsDificil = findViewById(R.id.btnSrsDificil);
        btnSrsBien = findViewById(R.id.btnSrsBien);
        btnSrsFacil = findViewById(R.id.btnSrsFacil);

        recibirDatosIntent();
        configurarBotones();
    }

    private void recibirDatosIntent() {
        Intent intent = getIntent();
        if (intent != null) {
            idItem = intent.getIntExtra(ListaTarjetasActivity.EXTRA_ID, -1);
            String termino = intent.getStringExtra(ListaTarjetasActivity.EXTRA_TERMINO);
            significadoDorso = intent.getStringExtra(ListaTarjetasActivity.EXTRA_SIGNIFICADO);
            String idioma = intent.getStringExtra(ListaTarjetasActivity.EXTRA_IDIOMA);
            String categoria = intent.getStringExtra(ListaTarjetasActivity.EXTRA_CATEGORIA);
            String nivel = intent.getStringExtra(ListaTarjetasActivity.EXTRA_NIVEL);
            String transcripcion = intent.getStringExtra(ListaTarjetasActivity.EXTRA_TRANSCRIPCION);
            ejemploUso = intent.getStringExtra(ListaTarjetasActivity.EXTRA_EJEMPLO);
            intervaloActual = intent.getIntExtra(ListaTarjetasActivity.EXTRA_INTERVALO, 0);
            repeticionesActuales = intent.getIntExtra(ListaTarjetasActivity.EXTRA_REPETICIONES, 0);

            tvDetalleMeta.setText(idioma + " - " + categoria + " - " + nivel);
            tvDetalleTermino.setText(termino);
            tvDetalleTranscripcion.setText(transcripcion);
        }
    }

    private void configurarBotones() {
        btnVoltearTarjeta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!reversoVisible) {
                    tvDetalleSignificado.setText(significadoDorso);
                    tvDetalleEjemplo.setText(ejemploUso);
                    tvDetalleEjemplo.setVisibility(View.VISIBLE);
                    reversoVisible = true;
                } else {
                    tvDetalleSignificado.setText(R.string.reverso_oculto_mensaje);
                    tvDetalleEjemplo.setVisibility(View.GONE);
                    reversoVisible = false;
                }
            }
        });

        btnReproducirAudio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DetalleTarjetaActivity.this, R.string.msg_audio_reproduciendo, Toast.LENGTH_SHORT).show();
            }
        });

        btnSrsOtraVez.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarEvaluacion(1);
            }
        });

        btnSrsDificil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarEvaluacion(2);
            }
        });

        btnSrsBien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarEvaluacion(3);
            }
        });

        btnSrsFacil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarEvaluacion(4);
            }
        });
    }
    private void guardarEvaluacion(int botonPulsado) {
        String dificultad = prefsManager.getDificultadTexto();
        int nuevosDias = MotorSrs.calcularDiasProximoRepaso(intervaloActual, botonPulsado, dificultad);

        if (idItem != -1) {
            dbHelper.actualizarProgresoSrs(idItem, nuevosDias, 2.5, repeticionesActuales + 1);
        }
        prefsManager.registrarRepasoCompletado();

        String mensaje = getString(R.string.texto_proximo_repaso) + " " + nuevosDias;
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
        finish();
    }
}