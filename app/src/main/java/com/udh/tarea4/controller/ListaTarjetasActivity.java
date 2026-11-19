package com.udh.tarea4.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.tarea4.R;
import com.udh.tarea4.model.MazoDataProvider;
import com.udh.tarea4.model.TarjetaMemoria;
import com.udh.tarea4.view.TarjetaAdapter;

import java.util.List;

public class ListaTarjetasActivity extends AppCompatActivity {


    public static final String EXTRA_TERMINO = "extra_termino";
    public static final String EXTRA_SIGNIFICADO = "extra_significado";
    public static final String EXTRA_IDIOMA = "extra_idioma";
    public static final String EXTRA_CATEGORIA = "extra_categoria";
    public static final String EXTRA_NIVEL = "extra_nivel";
    public static final String EXTRA_TRANSCRIPCION = "extra_transcripcion";
    public static final String EXTRA_EJEMPLO = "extra_ejemplo";

    private RecyclerView rvTarjetas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_tarjetas);

        rvTarjetas = findViewById(R.id.rvTarjetas);
        rvTarjetas.setLayoutManager(new LinearLayoutManager(this));

        List<TarjetaMemoria> tarjetas = MazoDataProvider.obtenerTarjetasEjemplo();

        TarjetaAdapter adapter = new TarjetaAdapter(tarjetas, tarjeta -> {
            Intent intent = new Intent(ListaTarjetasActivity.this, DetalleTarjetaActivity.class);
            intent.putExtra(EXTRA_TERMINO, tarjeta.getTerminoDelantero());
            intent.putExtra(EXTRA_SIGNIFICADO, tarjeta.getSignificadoDorso());
            intent.putExtra(EXTRA_IDIOMA, tarjeta.getIdiomaDestino());
            intent.putExtra(EXTRA_CATEGORIA, tarjeta.getCategoriaMazo());
            intent.putExtra(EXTRA_NIVEL, tarjeta.getNivelRequerido());
            intent.putExtra(EXTRA_TRANSCRIPCION, tarjeta.getTranscripcionAudio());
            intent.putExtra(EXTRA_EJEMPLO, tarjeta.getEjemploUso());
            startActivity(intent);
        });

        rvTarjetas.setAdapter(adapter);
    }
}