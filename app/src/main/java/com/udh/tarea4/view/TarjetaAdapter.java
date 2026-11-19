package com.udh.tarea4.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.tarea4.R;
import com.udh.tarea4.model.TarjetaMemoria;

import java.util.List;

public class TarjetaAdapter extends RecyclerView.Adapter<TarjetaAdapter.TarjetaViewHolder> {

    public interface OnTarjetaClickListener {
        void onTarjetaClick(TarjetaMemoria tarjeta);
    }

    private final List<TarjetaMemoria> listaTarjetas;
    private final OnTarjetaClickListener listener;

    public TarjetaAdapter(List<TarjetaMemoria> listaTarjetas, OnTarjetaClickListener listener) {
        this.listaTarjetas = listaTarjetas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TarjetaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarjeta, parent, false);
        return new TarjetaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull TarjetaViewHolder holder, int position) {
        TarjetaMemoria tarjeta = listaTarjetas.get(position);
        holder.tvItemTermino.setText(tarjeta.getTerminoDelantero());
        holder.tvItemIdioma.setText(tarjeta.getIdiomaDestino());
        String detalleMeta = tarjeta.getCategoriaMazo() + " • " + tarjeta.getNivelRequerido();
        holder.tvItemCategoriaNivel.setText(detalleMeta);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTarjetaClick(tarjeta);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaTarjetas != null ? listaTarjetas.size() : 0;
    }

    public static class TarjetaViewHolder extends RecyclerView.ViewHolder {
        final TextView tvItemTermino;
        final TextView tvItemIdioma;
        final TextView tvItemCategoriaNivel;

        public TarjetaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemTermino = itemView.findViewById(R.id.tvItemTermino);
            tvItemIdioma = itemView.findViewById(R.id.tvItemIdioma);
            tvItemCategoriaNivel = itemView.findViewById(R.id.tvItemCategoriaNivel);
        }
    }
}