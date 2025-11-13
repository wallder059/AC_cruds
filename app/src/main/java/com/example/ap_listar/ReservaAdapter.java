package com.example.ap_listar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ReservaAdapter extends RecyclerView.Adapter<ReservaAdapter.ReservaViewHolder> {

    private ArrayList<Reserva> listaReservas;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position, Reserva reserva);
    }

    public ReservaAdapter(ArrayList<Reserva> listaReservas) {
        this.listaReservas = listaReservas;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ReservaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reserva, parent, false);
        return new ReservaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservaViewHolder holder, int position) {
        Reserva reserva = listaReservas.get(position);
        holder.bind(reserva);
    }

    @Override
    public int getItemCount() {
        return listaReservas != null ? listaReservas.size() : 0;
    }

    public void actualizarLista(ArrayList<Reserva> nuevaLista) {
        this.listaReservas = nuevaLista;
        notifyDataSetChanged();
    }

    class ReservaViewHolder extends RecyclerView.ViewHolder {
        TextView tvReservaInfo, tvFechasReserva, tvEstadoReserva;

        public ReservaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvReservaInfo = itemView.findViewById(R.id.tvReservaInfo);
            tvFechasReserva = itemView.findViewById(R.id.tvFechasReserva);
            tvEstadoReserva = itemView.findViewById(R.id.tvEstadoReserva);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                        listener.onItemClick(getAdapterPosition(), listaReservas.get(getAdapterPosition()));
                    }
                }
            });
        }

        public void bind(Reserva reserva) {
            tvReservaInfo.setText("Reserva #" + reserva.getId_reserva() + " - Maq. #" + reserva.getId_maquinaria() + 
                " - Prod. #" + reserva.getId_productor());
            tvFechasReserva.setText("Reserva: " + (reserva.getFecha_reserva() != null ? reserva.getFecha_reserva() : "") + 
                " - Inicio: " + (reserva.getFecha_prevista_inicio() != null ? reserva.getFecha_prevista_inicio() : ""));
            tvEstadoReserva.setText("Estado: " + (reserva.getEstado_reserva() != null ? reserva.getEstado_reserva() : ""));
        }
    }
}

