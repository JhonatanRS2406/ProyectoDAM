package com.udh.tarea4.controller;

import android.os.Bundle;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.tarea4.R;

public class MainActivity extends AppCompatActivity {

    private Button btnIrMazo;
    private Button btnIrRegistro;
    private Button btnIrConfiguracion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnIrMazo = findViewById(R.id.btnIrMazo);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);
        btnIrConfiguracion = findViewById(R.id.btnIrConfiguracion);

        btnIrMazo.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ListaTarjetasActivity.class)));

        btnIrRegistro.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RegistroUsuarioActivity.class)));

        btnIrConfiguracion.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ConfiguracionEstudioActivity.class)));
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