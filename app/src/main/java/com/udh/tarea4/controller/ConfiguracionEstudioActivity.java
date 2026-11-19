package com.udh.tarea4.controller;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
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
import com.udh.tarea4.model.Preferencias;

public class ConfiguracionEstudioActivity extends AppCompatActivity {

    private EditText etMetaTarjetasDia;
    private Spinner spCategoriaMazo;
    private RadioGroup rgDificultadSrs;
    private CheckBox cbEjerciciosEscucha;
    private CheckBox cbModoOffline;
    private SwitchCompat swPriorizarVencidas;
    private Button btnGuardarConfig;
    private Preferencias prefsManager;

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
        prefsManager = new Preferencias(this);

        btnGuardarConfig.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validarYGuardar();
            }
        });
    }

    private void cargarDatosGuardados() {
        etMetaTarjetasDia.setText(String.valueOf(prefsManager.getMetaDiaria()));
        spCategoriaMazo.setSelection(prefsManager.getMazoPos());

        int difId = prefsManager.getDificultadId();
        if (difId != -1) {
            rgDificultadSrs.check(difId);
        }

        cbEjerciciosEscucha.setChecked(prefsManager.isEscuchaActiva());
        cbModoOffline.setChecked(prefsManager.isOfflineActivo());
        swPriorizarVencidas.setChecked(prefsManager.isPriorizarVencidas());
    }

    private void validarYGuardar() {
        String metaTexto = etMetaTarjetasDia.getText().toString().trim();

        if (TextUtils.isEmpty(metaTexto)) {
            etMetaTarjetasDia.setError(getString(R.string.error_campo_vacio));
            etMetaTarjetasDia.requestFocus();
            return;
        }

        int difSeleccionada = rgDificultadSrs.getCheckedRadioButtonId();
        if (difSeleccionada == -1) {
            Toast.makeText(this, R.string.error_seleccione_dificultad, Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rbElegido = findViewById(difSeleccionada);
        String textoDificultad = rbElegido.getText().toString();
        int metaNumero = Integer.parseInt(metaTexto);

        prefsManager.guardarConfiguracionSrs(
                metaNumero,
                spCategoriaMazo.getSelectedItemPosition(),
                difSeleccionada,
                textoDificultad,
                cbEjerciciosEscucha.isChecked(),
                cbModoOffline.isChecked(),
                swPriorizarVencidas.isChecked()
        );

        Toast.makeText(this, R.string.msg_config_guardada, Toast.LENGTH_SHORT).show();
        finish();
    }
}