package com.udh.tarea4.controller;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.tarea4.R;

public class RegistroUsuarioActivity extends AppCompatActivity {

    private EditText etNombreEstudiante;
    private EditText etCorreoEstudiante;
    private Spinner spIdiomaDestino;
    private RadioGroup rgNivelIdioma;
    private CheckBox cbPrivacidadDatos;
    private SwitchCompat swNotificacionDiaria;
    private Button btnGuardarRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_usuario);

        etNombreEstudiante = findViewById(R.id.etNombreEstudiante);
        etCorreoEstudiante = findViewById(R.id.etCorreoEstudiante);
        spIdiomaDestino = findViewById(R.id.spIdiomaDestino);
        rgNivelIdioma = findViewById(R.id.rgNivelIdioma);
        cbPrivacidadDatos = findViewById(R.id.cbPrivacidadDatos);
        swNotificacionDiaria = findViewById(R.id.swNotificacionDiaria);
        btnGuardarRegistro = findViewById(R.id.btnGuardarRegistro);

        btnGuardarRegistro.setOnClickListener(v -> validarFormularioRegistro());
    }

    private void validarFormularioRegistro() {
        String nombre = etNombreEstudiante.getText().toString().trim();
        String correo = etCorreoEstudiante.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            etNombreEstudiante.setError(getString(R.string.error_campo_vacio));
            etNombreEstudiante.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(correo)) {
            etCorreoEstudiante.setError(getString(R.string.error_campo_vacio));
            etCorreoEstudiante.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreoEstudiante.setError(getString(R.string.error_correo_invalido));
            etCorreoEstudiante.requestFocus();
            return;
        }

        if (rgNivelIdioma.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.error_seleccione_nivel, Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbPrivacidadDatos.isChecked()) {
            Toast.makeText(this, R.string.error_acepte_privacidad, Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, R.string.msg_registro_valido, Toast.LENGTH_LONG).show();
    }
}