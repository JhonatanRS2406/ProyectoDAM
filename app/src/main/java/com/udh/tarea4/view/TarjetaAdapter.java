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
        final TarjetaMemoria tarjeta = listaTarjetas.get(position);
        holder.tvItemTermino.setText(tarjeta.getTerminoDelantero());
        holder.tvItemIdioma.setText(tarjeta.getIdiomaDestino());

        String estadoRepaso;
        if (tarjeta.getIntervaloDias() > 0) {
            estadoRepaso = holder.itemView.getContext().getString(R.string.texto_proximo_repaso) + " " + tarjeta.getIntervaloDias();
        } else {
            estadoRepaso = holder.itemView.getContext().getString(R.string.estado_sin_repasar);
        }

        String info = tarjeta.getCategoriaMazo() + " - " + tarjeta.getNivelRequerido() + "\n" + estadoRepaso;
        holder.tvItemCategoriaNivel.setText(info);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onTarjetaClick(tarjeta);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        if (listaTarjetas == null) {
            return 0;
        }
        return listaTarjetas.size();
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