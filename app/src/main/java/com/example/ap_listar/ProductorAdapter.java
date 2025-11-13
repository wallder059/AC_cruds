package com.example.ap_listar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductorAdapter extends RecyclerView.Adapter<ProductorAdapter.ProductorViewHolder> {

    private ArrayList<Productor> listaProductores;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position, Productor productor);
    }

    public ProductorAdapter(ArrayList<Productor> listaProductores) {
        this.listaProductores = listaProductores;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_productor, parent, false);
        return new ProductorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductorViewHolder holder, int position) {
        Productor productor = listaProductores.get(position);
        holder.bind(productor);
    }

    @Override
    public int getItemCount() {
        return listaProductores != null ? listaProductores.size() : 0;
    }

    public void actualizarLista(ArrayList<Productor> nuevaLista) {
        this.listaProductores = nuevaLista;
        notifyDataSetChanged();
    }

    class ProductorViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreProductor, tvCiProductor, tvTipoProductor;

        public ProductorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreProductor = itemView.findViewById(R.id.tvNombreProductor);
            tvCiProductor = itemView.findViewById(R.id.tvCiProductor);
            tvTipoProductor = itemView.findViewById(R.id.tvTipoProductor);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                        listener.onItemClick(getAdapterPosition(), listaProductores.get(getAdapterPosition()));
                    }
                }
            });
        }

        public void bind(Productor productor) {
            tvNombreProductor.setText(productor.getNombre() + " " + productor.getApellido());
            tvCiProductor.setText("CI: " + (productor.getCi() != null ? productor.getCi() : ""));
            tvTipoProductor.setText("Tipo: " + (productor.getTipo_productor() != null ? productor.getTipo_productor() : ""));
        }
    }
}

