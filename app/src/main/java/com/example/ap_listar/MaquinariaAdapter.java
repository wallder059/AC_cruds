package com.example.ap_listar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MaquinariaAdapter extends RecyclerView.Adapter<MaquinariaAdapter.MaquinariaViewHolder> {

    private ArrayList<Maquinaria> listaMaquinarias;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position, Maquinaria maquinaria);
    }

    public MaquinariaAdapter(ArrayList<Maquinaria> listaMaquinarias) {
        this.listaMaquinarias = listaMaquinarias;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public MaquinariaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_maquinaria, parent, false);
        return new MaquinariaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MaquinariaViewHolder holder, int position) {
        Maquinaria maquinaria = listaMaquinarias.get(position);
        holder.bind(maquinaria);
    }

    @Override
    public int getItemCount() {
        return listaMaquinarias != null ? listaMaquinarias.size() : 0;
    }

    public void actualizarLista(ArrayList<Maquinaria> nuevaLista) {
        this.listaMaquinarias = nuevaLista;
        notifyDataSetChanged();
    }

    class MaquinariaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreMaquinaria, tvMarcaModelo, tvEstadoPrecio;

        public MaquinariaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreMaquinaria = itemView.findViewById(R.id.tvNombreMaquinaria);
            tvMarcaModelo = itemView.findViewById(R.id.tvMarcaModelo);
            tvEstadoPrecio = itemView.findViewById(R.id.tvEstadoPrecio);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                        listener.onItemClick(getAdapterPosition(), listaMaquinarias.get(getAdapterPosition()));
                    }
                }
            });
        }

        public void bind(Maquinaria maquinaria) {
            tvNombreMaquinaria.setText(maquinaria.getNombre_maquinaria());
            tvMarcaModelo.setText((maquinaria.getMarca() != null ? maquinaria.getMarca() : "") + 
                " " + (maquinaria.getModelo() != null ? maquinaria.getModelo() : "") + 
                " (" + maquinaria.getAño() + ")");
            tvEstadoPrecio.setText("Estado: " + (maquinaria.getEstado() != null ? maquinaria.getEstado() : "") + 
                " - Bs. " + maquinaria.getPrecio_por_dia() + "/día");
        }
    }
}

