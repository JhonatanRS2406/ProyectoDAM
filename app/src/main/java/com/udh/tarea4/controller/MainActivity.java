package com.udh.tarea4.controller;

import android.os.Bundle;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.tarea4.R;
import com.udh.tarea4.model.DatabaseHelper;
import com.udh.tarea4.model.Preferencias;

public class MainActivity extends AppCompatActivity {

    private Button btnIrMazo;
    private Button btnIrRegistro;
    private Button btnIrConfiguracion;
    private TextView tvBienvenidaTitulo;
    private TextView tvRachaValor;
    private TextView tvPendientesValor;
    private Preferencias prefsManager;
    private DatabaseHelper dbHelper;
    private ProgressBar pbMetaDiaria;
    private TextView tvProgresoMetaTexto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefsManager = new Preferencias(this);
        dbHelper = new DatabaseHelper(this);

        tvBienvenidaTitulo = findViewById(R.id.tvBienvenidaTitulo);
        tvRachaValor = findViewById(R.id.tvRachaValor);
        tvPendientesValor = findViewById(R.id.tvPendientesValor);
        pbMetaDiaria = findViewById(R.id.pbMetaDiaria);
        tvProgresoMetaTexto = findViewById(R.id.tvProgresoMetaTexto);

        btnIrMazo = findViewById(R.id.btnIrMazo);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);
        btnIrConfiguracion = findViewById(R.id.btnIrConfiguracion);

        btnIrMazo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ListaTarjetasActivity.class));
            }
        });

        btnIrRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RegistroUsuarioActivity.class));
            }
        });

        btnIrConfiguracion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ConfiguracionEstudioActivity.class));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        mostrarDatosActualizados();
    }

    private void mostrarDatosActualizados() {
        String nombre = prefsManager.getNombreEstudiante();
        if (!nombre.isEmpty()) {
            tvBienvenidaTitulo.setText(getString(R.string.texto_hola) + " " + nombre);
        } else {
            tvBienvenidaTitulo.setText(R.string.bienvenida_titulo);
        }

        int racha = prefsManager.getRachaDias();
        int repasadasHoy = prefsManager.getTarjetasRepasadasHoy();
        tvRachaValor.setText(racha + " " + getString(R.string.texto_dias_racha) + " " + repasadasHoy);

        int totalTarjetas = dbHelper.contarTarjetas();
        int meta = prefsManager.getMetaDiaria();
        tvPendientesValor.setText(totalTarjetas + " " + getString(R.string.texto_total_tarjetas) + " " + meta);

        pbMetaDiaria.setMax(meta);
        pbMetaDiaria.setProgress(repasadasHoy);
        tvProgresoMetaTexto.setText(repasadasHoy + " de " + meta + " tarjetas repasadas hoy");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_mazo) {
            startActivity(new Intent(this, ListaTarjetasActivity.class));
            return true;
        } else if (id == R.id.action_estadisticas) {
            startActivity(new Intent(this, EstadisticasActivity.class));
            return true;
        } else if (id == R.id.action_quiz) {
            startActivity(new Intent(this, QuizActivity.class));
            return true;
        } else if (id == R.id.action_escritura) {
            startActivity(new Intent(this, EscrituraActivity.class));
            return true;
        } else if (id == R.id.action_registro) {
            startActivity(new Intent(this, RegistroUsuarioActivity.class));
            return true;
        } else if (id == R.id.action_configuracion) {
            startActivity(new Intent(this, ConfiguracionEstudioActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}