package com.example.ap_listar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PrestamoAdapter extends RecyclerView.Adapter<PrestamoAdapter.PrestamoViewHolder> {

    private ArrayList<Prestamo> listaPrestamos;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position, Prestamo prestamo);
    }

    public PrestamoAdapter(ArrayList<Prestamo> listaPrestamos) {
        this.listaPrestamos = listaPrestamos;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public PrestamoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_prestamo, parent, false);
        return new PrestamoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PrestamoViewHolder holder, int position) {
        Prestamo prestamo = listaPrestamos.get(position);
        holder.bind(prestamo);
    }

    @Override
    public int getItemCount() {
        return listaPrestamos != null ? listaPrestamos.size() : 0;
    }

    public void actualizarLista(ArrayList<Prestamo> nuevaLista) {
        this.listaPrestamos = nuevaLista;
        notifyDataSetChanged();
    }

    class PrestamoViewHolder extends RecyclerView.ViewHolder {
        TextView tvPrestamoInfo, tvFechas, tvMontoEstado;

        public PrestamoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPrestamoInfo = itemView.findViewById(R.id.tvPrestamoInfo);
            tvFechas = itemView.findViewById(R.id.tvFechas);
            tvMontoEstado = itemView.findViewById(R.id.tvMontoEstado);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                        listener.onItemClick(getAdapterPosition(), listaPrestamos.get(getAdapterPosition()));
                    }
                }
            });
        }

        public void bind(Prestamo prestamo) {
            tvPrestamoInfo.setText("Préstamo #" + prestamo.getId_prestamo());
            tvFechas.setText("Inicio: " + (prestamo.getFecha_inicio() != null ? prestamo.getFecha_inicio() : "") + 
                " - Fin: " + (prestamo.getFecha_fin() != null ? prestamo.getFecha_fin() : ""));
            tvMontoEstado.setText("Bs. " + prestamo.getMonto_total() + " - " + 
                (prestamo.getEstado_prestamo() != null ? prestamo.getEstado_prestamo() : ""));
        }
    }
}

