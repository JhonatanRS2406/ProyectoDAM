package com.udh.tarea4.controller;

import android.os.Bundle;
import android.text.TextUtils;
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

public class ConfiguracionEstudioActivity extends AppCompatActivity {

    private EditText etMetaTarjetasDia;
    private Spinner spCategoriaMazo;
    private RadioGroup rgDificultadSrs;
    private CheckBox cbEjerciciosEscucha;
    private CheckBox cbModoOffline;
    private SwitchCompat swPriorizarVencidas;
    private Button btnGuardarConfig;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracion_estudio);

        etMetaTarjetasDia = findViewById(R.id.etMetaTarjetasDia);
        spCategoriaMazo = findViewById(R.id.spCategoriaMazo);
        rgDificultadSrs = findViewById(R.id.rgDificultadSrs);
        cbEjerciciosEscucha = findViewById(R.id.cbEjerciciosEscucha);
        cbModoOffline = findViewById(R.id.cbModoOffline);
        swPriorizarVencidas = findViewById(R.id.swPriorizarVencidas);
        btnGuardarConfig = findViewById(R.id.btnGuardarConfig);

        btnGuardarConfig.setOnClickListener(v -> validarFormularioConfiguracion());
    }

    private void validarFormularioConfiguracion() {
        String meta = etMetaTarjetasDia.getText().toString().trim();

        if (TextUtils.isEmpty(meta)) {
            etMetaTarjetasDia.setError(getString(R.string.error_campo_vacio));
            etMetaTarjetasDia.requestFocus();
            return;
        }

        if (rgDificultadSrs.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.error_seleccione_dificultad, Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, R.string.msg_config_valida, Toast.LENGTH_LONG).show();
    }
}