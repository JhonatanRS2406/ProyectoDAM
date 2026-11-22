package com.udh.tarea4.controller;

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
import com.udh.tarea4.model.TarjetaMemoria;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuizPuntaje;
    private TextView tvQuizIdioma;
    private TextView tvQuizPalabra;
    private Button btnOpcion1;
    private Button btnOpcion2;
    private Button btnOpcion3;
    private Button btnOpcion4;
    private TextView tvQuizResultado;
    private Button btnQuizSiguiente;

    private List<TarjetaMemoria> listaTarjetas;
    private TarjetaMemoria tarjetaCorrecta;
    private Random random;
    private int aciertos = 0;
    private int respondidas = 0;
    private boolean preguntaRespondida = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        listaTarjetas = dbHelper.obtenerTodasLasTarjetas();
        random = new Random();

        tvQuizPuntaje = findViewById(R.id.tvQuizPuntaje);
        tvQuizIdioma = findViewById(R.id.tvQuizIdioma);
        tvQuizPalabra = findViewById(R.id.tvQuizPalabra);
        btnOpcion1 = findViewById(R.id.btnOpcion1);
        btnOpcion2 = findViewById(R.id.btnOpcion2);
        btnOpcion3 = findViewById(R.id.btnOpcion3);
        btnOpcion4 = findViewById(R.id.btnOpcion4);
        tvQuizResultado = findViewById(R.id.tvQuizResultado);
        btnQuizSiguiente = findViewById(R.id.btnQuizSiguiente);

        if (listaTarjetas.size() < 4) {
            Toast.makeText(this, R.string.msg_quiz_minimo, Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        configurarListeners();
        cargarNuevaPregunta();
    }

    private void configurarListeners() {
        View.OnClickListener listenerOpciones = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button botonPulsado = (Button) v;
                verificarRespuesta(botonPulsado.getText().toString());
            }
        };

        btnOpcion1.setOnClickListener(listenerOpciones);
        btnOpcion2.setOnClickListener(listenerOpciones);
        btnOpcion3.setOnClickListener(listenerOpciones);
        btnOpcion4.setOnClickListener(listenerOpciones);

        btnQuizSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarNuevaPregunta();
            }
        });
    }

    private void cargarNuevaPregunta() {
        preguntaRespondida = false;
        tvQuizResultado.setText("");
        tvQuizPuntaje.setText("Aciertos: " + aciertos + " de " + respondidas);

        int indiceCorrecto = random.nextInt(listaTarjetas.size());
        tarjetaCorrecta = listaTarjetas.get(indiceCorrecto);

        tvQuizIdioma.setText(tarjetaCorrecta.getIdiomaDestino() + " - " + tarjetaCorrecta.getCategoriaMazo());
        tvQuizPalabra.setText(tarjetaCorrecta.getTerminoDelantero());

        List<String> opciones = new ArrayList<>();
        opciones.add(tarjetaCorrecta.getSignificadoDorso());

        while (opciones.size() < 4) {
            int indiceAzar = random.nextInt(listaTarjetas.size());
            String significadoCandidato = listaTarjetas.get(indiceAzar).getSignificadoDorso();
            if (!opciones.contains(significadoCandidato)) {
                opciones.add(significadoCandidato);
            }
        }

        Collections.shuffle(opciones);
        btnOpcion1.setText(opciones.get(0));
        btnOpcion2.setText(opciones.get(1));
        btnOpcion3.setText(opciones.get(2));
        btnOpcion4.setText(opciones.get(3));
    }

    private void verificarRespuesta(String textoElegido) {
        if (preguntaRespondida) {
            return;
        }

        preguntaRespondida = true;
        respondidas = respondidas + 1;

        if (textoElegido.equals(tarjetaCorrecta.getSignificadoDorso())) {
            aciertos = aciertos + 1;
            tvQuizResultado.setText(getString(R.string.msg_respuesta_correcta));
        } else {
            tvQuizResultado.setText(getString(R.string.msg_respuesta_incorrecta) + " " + tarjetaCorrecta.getSignificadoDorso());
        }

        tvQuizPuntaje.setText("Aciertos: " + aciertos + " de " + respondidas);
    }
}