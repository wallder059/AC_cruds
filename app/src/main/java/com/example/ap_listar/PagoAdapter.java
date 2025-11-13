package com.example.ap_listar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PagoAdapter extends RecyclerView.Adapter<PagoAdapter.PagoViewHolder> {

    private ArrayList<Pago> listaPagos;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position, Pago pago);
    }

    public PagoAdapter(ArrayList<Pago> listaPagos) {
        this.listaPagos = listaPagos;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public PagoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pago, parent, false);
        return new PagoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PagoViewHolder holder, int position) {
        Pago pago = listaPagos.get(position);
        holder.bind(pago);
    }

    @Override
    public int getItemCount() {
        return listaPagos != null ? listaPagos.size() : 0;
    }

    public void actualizarLista(ArrayList<Pago> nuevaLista) {
        this.listaPagos = nuevaLista;
        notifyDataSetChanged();
    }

    class PagoViewHolder extends RecyclerView.ViewHolder {
        TextView tvPagoInfo, tvMontoMetodo, tvFechaPago;

        public PagoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPagoInfo = itemView.findViewById(R.id.tvPagoInfo);
            tvMontoMetodo = itemView.findViewById(R.id.tvMontoMetodo);
            tvFechaPago = itemView.findViewById(R.id.tvFechaPago);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                        listener.onItemClick(getAdapterPosition(), listaPagos.get(getAdapterPosition()));
                    }
                }
            });
        }

        public void bind(Pago pago) {
            tvPagoInfo.setText("Pago #" + pago.getId_pago() + " - Préstamo #" + pago.getId_prestamo());
            tvMontoMetodo.setText("Bs. " + pago.getMonto_pagado() + " - " + 
                (pago.getMetodo_pago() != null ? pago.getMetodo_pago() : ""));
            tvFechaPago.setText("Fecha: " + (pago.getFecha_pago() != null ? pago.getFecha_pago() : ""));
        }
    }
}

