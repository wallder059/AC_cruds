package com.example.ap_listar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MantenimientoAdapter extends RecyclerView.Adapter<MantenimientoAdapter.MantenimientoViewHolder> {

    private ArrayList<Mantenimiento> listaMantenimientos;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position, Mantenimiento mantenimiento);
    }

    public MantenimientoAdapter(ArrayList<Mantenimiento> listaMantenimientos) {
        this.listaMantenimientos = listaMantenimientos;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public MantenimientoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mantenimiento, parent, false);
        return new MantenimientoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MantenimientoViewHolder holder, int position) {
        Mantenimiento mantenimiento = listaMantenimientos.get(position);
        holder.bind(mantenimiento);
    }

    @Override
    public int getItemCount() {
        return listaMantenimientos != null ? listaMantenimientos.size() : 0;
    }

    public void actualizarLista(ArrayList<Mantenimiento> nuevaLista) {
        this.listaMantenimientos = nuevaLista;
        notifyDataSetChanged();
    }

    class MantenimientoViewHolder extends RecyclerView.ViewHolder {
        TextView tvMantenimientoInfo, tvDescripcion, tvCostoFecha;

        public MantenimientoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMantenimientoInfo = itemView.findViewById(R.id.tvMantenimientoInfo);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvCostoFecha = itemView.findViewById(R.id.tvCostoFecha);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                        listener.onItemClick(getAdapterPosition(), listaMantenimientos.get(getAdapterPosition()));
                    }
                }
            });
        }

        public void bind(Mantenimiento mantenimiento) {
            tvMantenimientoInfo.setText("Mantenimiento #" + mantenimiento.getId_mantenimiento() + " - Maq. #" + mantenimiento.getId_maquinaria());
            tvDescripcion.setText(mantenimiento.getDescripcion_trabajo() != null ? mantenimiento.getDescripcion_trabajo() : "");
            tvCostoFecha.setText("Bs. " + mantenimiento.getCosto() + " - " + 
                (mantenimiento.getFecha_mantenimiento() != null ? mantenimiento.getFecha_mantenimiento() : ""));
        }
    }
}

