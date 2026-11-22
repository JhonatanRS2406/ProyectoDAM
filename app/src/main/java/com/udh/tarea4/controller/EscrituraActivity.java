package com.udh.tarea4.controller;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.tarea4.R;
import com.udh.tarea4.model.DatabaseHelper;
import com.udh.tarea4.model.TarjetaMemoria;

import java.util.List;
import java.util.Random;

public class EscrituraActivity extends AppCompatActivity {

    private TextView tvEscrituraContador;
    private TextView tvEscrituraIdioma;
    private TextView tvEscrituraSignificado;
    private TextView tvEscrituraPista;
    private EditText etRespuestaEscritura;
    private Button btnComprobarEscritura;
    private TextView tvEscrituraFeedback;
    private Button btnSiguienteEscritura;

    private List<TarjetaMemoria> listaTarjetas;
    private TarjetaMemoria tarjetaActual;
    private Random random;
    private int correctas = 0;
    private int intentos = 0;
    private boolean yaComprobado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_escritura);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        listaTarjetas = dbHelper.obtenerTodasLasTarjetas();
        random = new Random();

        tvEscrituraContador = findViewById(R.id.tvEscrituraContador);
        tvEscrituraIdioma = findViewById(R.id.tvEscrituraIdioma);
        tvEscrituraSignificado = findViewById(R.id.tvEscrituraSignificado);
        tvEscrituraPista = findViewById(R.id.tvEscrituraPista);
        etRespuestaEscritura = findViewById(R.id.etRespuestaEscritura);
        btnComprobarEscritura = findViewById(R.id.btnComprobarEscritura);
        tvEscrituraFeedback = findViewById(R.id.tvEscrituraFeedback);
        btnSiguienteEscritura = findViewById(R.id.btnSiguienteEscritura);

        btnComprobarEscritura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobarRespuesta();
            }
        });

        btnSiguienteEscritura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarTarjetaAleatoria();
            }
        });

        cargarTarjetaAleatoria();
    }

    private void cargarTarjetaAleatoria() {
        if (listaTarjetas == null || listaTarjetas.isEmpty()) {
            return;
        }

        yaComprobado = false;
        etRespuestaEscritura.setText("");
        tvEscrituraFeedback.setText("");
        tvEscrituraContador.setText("Correctas: " + correctas + " de " + intentos);

        int indice = random.nextInt(listaTarjetas.size());
        tarjetaActual = listaTarjetas.get(indice);

        tvEscrituraIdioma.setText("Idioma destino: " + tarjetaActual.getIdiomaDestino());
        tvEscrituraSignificado.setText(tarjetaActual.getSignificadoDorso());
        tvEscrituraPista.setText("Pronunciación: " + tarjetaActual.getTranscripcionAudio());
    }

    private void comprobarRespuesta() {
        if (yaComprobado || tarjetaActual == null) {
            return;
        }

        String respuestaUsuario = etRespuestaEscritura.getText().toString().trim();
        if (TextUtils.isEmpty(respuestaUsuario)) {
            etRespuestaEscritura.setError(getString(R.string.error_campo_vacio));
            etRespuestaEscritura.requestFocus();
            return;
        }

        yaComprobado = true;
        intentos = intentos + 1;

        if (respuestaUsuario.equalsIgnoreCase(tarjetaActual.getTerminoDelantero())) {
            correctas = correctas + 1;
            tvEscrituraFeedback.setText(getString(R.string.msg_respuesta_correcta));
        } else {
            tvEscrituraFeedback.setText(getString(R.string.msg_respuesta_incorrecta) + " " + tarjetaActual.getTerminoDelantero());
        }

        tvEscrituraContador.setText("Correctas: " + correctas + " de " + intentos);
    }
}