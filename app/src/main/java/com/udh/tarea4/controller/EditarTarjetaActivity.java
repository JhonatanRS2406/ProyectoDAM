package com.udh.tarea4.controller;

import android.content.Intent;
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

public class EditarTarjetaActivity extends AppCompatActivity {

    private EditText etEditarTermino;
    private EditText etEditarSignificado;
    private Spinner spEditarIdioma;
    private Spinner spEditarCategoria;
    private Spinner spEditarNivel;
    private EditText etEditarTranscripcion;
    private EditText etEditarEjemplo;
    private Button btnGuardarCambiosTarjeta;

    private DatabaseHelper dbHelper;
    private int idItem = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_tarjeta);

        dbHelper = new DatabaseHelper(this);

        etEditarTermino = findViewById(R.id.etEditarTermino);
        etEditarSignificado = findViewById(R.id.etEditarSignificado);
        spEditarIdioma = findViewById(R.id.spEditarIdioma);
        spEditarCategoria = findViewById(R.id.spEditarCategoria);
        spEditarNivel = findViewById(R.id.spEditarNivel);
        etEditarTranscripcion = findViewById(R.id.etEditarTranscripcion);
        etEditarEjemplo = findViewById(R.id.etEditarEjemplo);
        btnGuardarCambiosTarjeta = findViewById(R.id.btnGuardarCambiosTarjeta);

        cargarDatosTarjeta();

        btnGuardarCambiosTarjeta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarCambios();
            }
        });
    }

    private void cargarDatosTarjeta() {
        Intent intent = getIntent();
        if (intent != null) {
            idItem = intent.getIntExtra(ListaTarjetasActivity.EXTRA_ID, -1);
            etEditarTermino.setText(intent.getStringExtra(ListaTarjetasActivity.EXTRA_TERMINO));
            etEditarSignificado.setText(intent.getStringExtra(ListaTarjetasActivity.EXTRA_SIGNIFICADO));
            etEditarTranscripcion.setText(intent.getStringExtra(ListaTarjetasActivity.EXTRA_TRANSCRIPCION));
            etEditarEjemplo.setText(intent.getStringExtra(ListaTarjetasActivity.EXTRA_EJEMPLO));

            seleccionarOpcionSpinner(spEditarIdioma, intent.getStringExtra(ListaTarjetasActivity.EXTRA_IDIOMA));
            seleccionarOpcionSpinner(spEditarCategoria, intent.getStringExtra(ListaTarjetasActivity.EXTRA_CATEGORIA));
            seleccionarOpcionSpinner(spEditarNivel, intent.getStringExtra(ListaTarjetasActivity.EXTRA_NIVEL));
        }
    }

    private void seleccionarOpcionSpinner(Spinner spinner, String valorBuscado) {
        if (valorBuscado == null) {
            return;
        }
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(valorBuscado)) {
                spinner.setSelection(i);
                break;
            }
        }
    }

    private void guardarCambios() {
        String termino = etEditarTermino.getText().toString().trim();
        String significado = etEditarSignificado.getText().toString().trim();

        if (TextUtils.isEmpty(termino)) {
            etEditarTermino.setError(getString(R.string.error_campo_vacio));
            etEditarTermino.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(significado)) {
            etEditarSignificado.setError(getString(R.string.error_campo_vacio));
            etEditarSignificado.requestFocus();
            return;
        }

        String idioma = spEditarIdioma.getSelectedItem().toString();
        String categoria = spEditarCategoria.getSelectedItem().toString();
        String nivel = spEditarNivel.getSelectedItem().toString();

        String transcripcion = etEditarTranscripcion.getText().toString().trim();
        if (transcripcion.isEmpty()) {
            transcripcion = "/-/";
        }

        String ejemplo = etEditarEjemplo.getText().toString().trim();
        if (ejemplo.isEmpty()) {
            ejemplo = termino;
        }

        TarjetaMemoria tarjetaEditada = new TarjetaMemoria(
                idItem,
                termino,
                significado,
                idioma,
                categoria,
                nivel,
                transcripcion,
                ejemplo
        );

        boolean actualizado = dbHelper.actualizarTarjeta(tarjetaEditada);
        if (actualizado) {
            Toast.makeText(this, R.string.msg_tarjeta_actualizada, Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}