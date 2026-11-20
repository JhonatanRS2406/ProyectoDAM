package com.udh.tarea4.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.tarea4.R;
import com.udh.tarea4.model.DatabaseHelper;
import com.udh.tarea4.model.TarjetaMemoria;
import com.udh.tarea4.view.TarjetaAdapter;

import java.util.List;

public class ListaTarjetasActivity extends AppCompatActivity {


    public static final String EXTRA_ID = "extra_id";
    public static final String EXTRA_TERMINO = "extra_termino";
    public static final String EXTRA_SIGNIFICADO = "extra_significado";
    public static final String EXTRA_IDIOMA = "extra_idioma";
    public static final String EXTRA_CATEGORIA = "extra_categoria";
    public static final String EXTRA_NIVEL = "extra_nivel";
    public static final String EXTRA_TRANSCRIPCION = "extra_transcripcion";
    public static final String EXTRA_EJEMPLO = "extra_ejemplo";
    public static final String EXTRA_INTERVALO = "extra_intervalo";
    public static final String EXTRA_REPETICIONES = "extra_repeticiones";

    private RecyclerView rvTarjetas;
    private Button btnNuevaTarjetaLista;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_tarjetas);

        dbHelper = new DatabaseHelper(this);

        rvTarjetas = findViewById(R.id.rvTarjetas);
        rvTarjetas.setLayoutManager(new LinearLayoutManager(this));

        btnNuevaTarjetaLista = findViewById(R.id.btnNuevaTarjetaLista);
        btnNuevaTarjetaLista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ListaTarjetasActivity.this, AgregarTarjetaActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarListaDesdeSqlite();
    }

    private void cargarListaDesdeSqlite() {
        List<TarjetaMemoria> tarjetas = dbHelper.obtenerTodasLasTarjetas();

        TarjetaAdapter adapter = new TarjetaAdapter(tarjetas, new TarjetaAdapter.OnTarjetaClickListener() {
            @Override
            public void onTarjetaClick(TarjetaMemoria tarjeta) {
                Intent intent = new Intent(ListaTarjetasActivity.this, DetalleTarjetaActivity.class);
                intent.putExtra(EXTRA_ID, tarjeta.getIdItem());
                intent.putExtra(EXTRA_TERMINO, tarjeta.getTerminoDelantero());
                intent.putExtra(EXTRA_SIGNIFICADO, tarjeta.getSignificadoDorso());
                intent.putExtra(EXTRA_IDIOMA, tarjeta.getIdiomaDestino());
                intent.putExtra(EXTRA_CATEGORIA, tarjeta.getCategoriaMazo());
                intent.putExtra(EXTRA_NIVEL, tarjeta.getNivelRequerido());
                intent.putExtra(EXTRA_TRANSCRIPCION, tarjeta.getTranscripcionAudio());
                intent.putExtra(EXTRA_EJEMPLO, tarjeta.getEjemploUso());
                intent.putExtra(EXTRA_INTERVALO, tarjeta.getIntervaloDias());
                intent.putExtra(EXTRA_REPETICIONES, tarjeta.getRepeticiones());
                startActivity(intent);
            }
        });

        rvTarjetas.setAdapter(adapter);
    }
}