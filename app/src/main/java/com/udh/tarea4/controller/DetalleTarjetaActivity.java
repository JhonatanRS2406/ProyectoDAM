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

    private String significadoDorso;
    private String ejemploUso;
    private boolean reversoVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarjeta);

        enlazarVistas();
        cargarDatosDesdeIntent();
        configurarEventos();
    }

    private void enlazarVistas() {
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
    }

    private void cargarDatosDesdeIntent() {
        Intent intent = getIntent();
        if (intent != null) {
            String termino = intent.getStringExtra(ListaTarjetasActivity.EXTRA_TERMINO);
            significadoDorso = intent.getStringExtra(ListaTarjetasActivity.EXTRA_SIGNIFICADO);
            String idioma = intent.getStringExtra(ListaTarjetasActivity.EXTRA_IDIOMA);
            String categoria = intent.getStringExtra(ListaTarjetasActivity.EXTRA_CATEGORIA);
            String nivel = intent.getStringExtra(ListaTarjetasActivity.EXTRA_NIVEL);
            String transcripcion = intent.getStringExtra(ListaTarjetasActivity.EXTRA_TRANSCRIPCION);
            ejemploUso = intent.getStringExtra(ListaTarjetasActivity.EXTRA_EJEMPLO);

            String cabecera = idioma + " • " + categoria + " • " + nivel;
            tvDetalleMeta.setText(cabecera);
            tvDetalleTermino.setText(termino);
            tvDetalleTranscripcion.setText(transcripcion);
        }
    }

    private void configurarEventos() {
        btnVoltearTarjeta.setOnClickListener(v -> {
            reversoVisible = !reversoVisible;
            if (reversoVisible) {
                tvDetalleSignificado.setText(significadoDorso);
                tvDetalleEjemplo.setText(ejemploUso);
                tvDetalleEjemplo.setVisibility(View.VISIBLE);
            } else {
                tvDetalleSignificado.setText(R.string.reverso_oculto_mensaje);
                tvDetalleEjemplo.setVisibility(View.GONE);
            }
        });

        btnReproducirAudio.setOnClickListener(v ->
                Toast.makeText(this, R.string.msg_audio_reproduciendo, Toast.LENGTH_SHORT).show());

        View.OnClickListener listenerCalificacion = v ->
                Toast.makeText(this, R.string.msg_calificacion_registrada, Toast.LENGTH_SHORT).show();

        btnSrsOtraVez.setOnClickListener(listenerCalificacion);
        btnSrsDificil.setOnClickListener(listenerCalificacion);
        btnSrsBien.setOnClickListener(listenerCalificacion);
        btnSrsFacil.setOnClickListener(listenerCalificacion);
    }
}