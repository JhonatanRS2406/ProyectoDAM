package com.udh.tarea4.controller;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.tarea4.R;
import com.udh.tarea4.model.DatabaseHelper;
import com.udh.tarea4.model.TarjetaMemoria;

public class AgregarTarjetaActivity extends AppCompatActivity {

    private EditText etNuevoTermino;
    private EditText etNuevoSignificado;
    private Spinner spNuevoIdioma;
    private Spinner spNuevaCategoria;
    private Spinner spNuevoNivel;
    private EditText etNuevaTranscripcion;
    private EditText etNuevoEjemplo;
    private Button btnGuardarNuevaTarjeta;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_tarjeta);

        dbHelper = new DatabaseHelper(this);

        etNuevoTermino = findViewById(R.id.etNuevoTermino);
        etNuevoSignificado = findViewById(R.id.etNuevoSignificado);
        spNuevoIdioma = findViewById(R.id.spNuevoIdioma);
        spNuevaCategoria = findViewById(R.id.spNuevaCategoria);
        spNuevoNivel = findViewById(R.id.spNuevoNivel);
        etNuevaTranscripcion = findViewById(R.id.etNuevaTranscripcion);
        etNuevoEjemplo = findViewById(R.id.etNuevoEjemplo);
        btnGuardarNuevaTarjeta = findViewById(R.id.btnGuardarNuevaTarjeta);

        btnGuardarNuevaTarjeta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarTarjeta();
            }
        });
    }

    private void guardarTarjeta() {
        String termino = etNuevoTermino.getText().toString().trim();
        String significado = etNuevoSignificado.getText().toString().trim();

        if (TextUtils.isEmpty(termino)) {
            etNuevoTermino.setError(getString(R.string.error_campo_vacio));
            etNuevoTermino.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(significado)) {
            etNuevoSignificado.setError(getString(R.string.error_campo_vacio));
            etNuevoSignificado.requestFocus();
            return;
        }

        String idioma = spNuevoIdioma.getSelectedItem().toString();
        String categoria = spNuevaCategoria.getSelectedItem().toString();
        String nivel = spNuevoNivel.getSelectedItem().toString();

        String transcripcion = etNuevaTranscripcion.getText().toString().trim();
        if (transcripcion.isEmpty()) {
            transcripcion = "/-/";
        }

        String ejemplo = etNuevoEjemplo.getText().toString().trim();
        if (ejemplo.isEmpty()) {
            ejemplo = termino;
        }

        TarjetaMemoria nuevaTarjeta = new TarjetaMemoria(
                0,
                termino,
                significado,
                idioma,
                categoria,
                nivel,
                transcripcion,
                ejemplo
        );

        long idInsertado = dbHelper.insertarTarjeta(nuevaTarjeta);
        if (idInsertado != -1) {
            Toast.makeText(this, R.string.msg_tarjeta_guardada, Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}