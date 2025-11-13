package com.example.ap_listar;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class GestionReservaActivity extends AppCompatActivity {

    Spinner spnMaquinaria, spnProductor, spnEstadoReserva;
    EditText edtFechaReserva, edtFechaPrevistaInicio;
    Button btnGuardar, btnEditar, btnEliminar;
    RecyclerView rvReservas;
    BDSalar db;
    ReservaAdapter adapter;
    ArrayList<Reserva> listaReservas;
    ArrayList<Maquinaria> listaMaquinarias;
    ArrayList<Productor> listaProductores;
    int reservaSeleccionadaId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_reserva);

        spnMaquinaria = findViewById(R.id.spnMaquinaria);
        spnProductor = findViewById(R.id.spnProductor);
        spnEstadoReserva = findViewById(R.id.spnEstadoReserva);
        edtFechaReserva = findViewById(R.id.etFechaReserva);
        edtFechaPrevistaInicio = findViewById(R.id.etFechaPrevistaInicio);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);
        rvReservas = findViewById(R.id.rvReservas);

        db = new BDSalar(this);
        listaReservas = new ArrayList<>();
        listaMaquinarias = new ArrayList<>();
        listaProductores = new ArrayList<>();

        rvReservas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ReservaAdapter(listaReservas);
        rvReservas.setAdapter(adapter);

        cargarEstadosReserva();
        cargarMaquinarias();
        cargarProductores();
        cargarReservas();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarReserva();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editarReserva();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarReserva();
            }
        });

        adapter.setOnItemClickListener(new ReservaAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, Reserva reserva) {
                reservaSeleccionadaId = reserva.getId_reserva();
                edtFechaReserva.setText(reserva.getFecha_reserva());
                edtFechaPrevistaInicio.setText(reserva.getFecha_prevista_inicio());
                
                // Seleccionar maquinaria
                int idMaquinaria = reserva.getId_maquinaria();
                for (int i = 0; i < spnMaquinaria.getCount(); i++) {
                    Maquinaria maq = (Maquinaria) spnMaquinaria.getItemAtPosition(i);
                    if (maq.getId_maquinaria() == idMaquinaria) {
                        spnMaquinaria.setSelection(i);
                        break;
                    }
                }
                
                // Seleccionar productor
                int idProductor = reserva.getId_productor();
                for (int i = 0; i < spnProductor.getCount(); i++) {
                    Productor prod = (Productor) spnProductor.getItemAtPosition(i);
                    if (prod.getId_productor() == idProductor) {
                        spnProductor.setSelection(i);
                        break;
                    }
                }
                
                // Seleccionar estado
                String estado = reserva.getEstado_reserva();
                if (estado != null) {
                    for (int i = 0; i < spnEstadoReserva.getCount(); i++) {
                        if (spnEstadoReserva.getItemAtPosition(i).toString().equals(estado)) {
                            spnEstadoReserva.setSelection(i);
                            break;
                        }
                    }
                }
            }
        });
    }

    private void cargarEstadosReserva() {
        String[] estados = {"Pendiente", "Confirmada", "Cancelada"};
        ArrayAdapter<String> adapterEstado = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, estados);
        adapterEstado.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnEstadoReserva.setAdapter(adapterEstado);
    }

    private void cargarMaquinarias() {
        listaMaquinarias = db.obtenerTodasMaquinarias();
        ArrayAdapter<Maquinaria> adapterMaq = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaMaquinarias);
        adapterMaq.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnMaquinaria.setAdapter(adapterMaq);
    }

    private void cargarProductores() {
        listaProductores = db.obtenerTodosProductores();
        ArrayAdapter<Productor> adapterProd = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaProductores);
        adapterProd.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnProductor.setAdapter(adapterProd);
    }

    private void cargarReservas() {
        listaReservas = db.obtenerTodasReservas();
        adapter.actualizarLista(listaReservas);
    }

    private void guardarReserva() {
        Maquinaria maqSeleccionada = (Maquinaria) spnMaquinaria.getSelectedItem();
        Productor prodSeleccionado = (Productor) spnProductor.getSelectedItem();
        String fechaReserva = edtFechaReserva.getText().toString().trim();
        String fechaPrevista = edtFechaPrevistaInicio.getText().toString().trim();
        String estado = spnEstadoReserva.getSelectedItem().toString();

        if (maqSeleccionada == null || prodSeleccionado == null || fechaReserva.isEmpty() || fechaPrevista.isEmpty()) {
            Toast.makeText(this, "Maquinaria, productor y fechas son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Reserva nuevaReserva = new Reserva(maqSeleccionada.getId_maquinaria(), prodSeleccionado.getId_productor(), 
                fechaReserva, fechaPrevista, estado);
        if (db.insertarReserva(nuevaReserva)) {
            Toast.makeText(this, "Reserva guardada exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarReservas();
        } else {
            Toast.makeText(this, "Error al guardar la reserva", Toast.LENGTH_SHORT).show();
        }
    }

    private void editarReserva() {
        if (reservaSeleccionadaId == -1) {
            Toast.makeText(this, "Seleccione una reserva para editar", Toast.LENGTH_SHORT).show();
            return;
        }

        Maquinaria maqSeleccionada = (Maquinaria) spnMaquinaria.getSelectedItem();
        Productor prodSeleccionado = (Productor) spnProductor.getSelectedItem();
        String fechaReserva = edtFechaReserva.getText().toString().trim();
        String fechaPrevista = edtFechaPrevistaInicio.getText().toString().trim();
        String estado = spnEstadoReserva.getSelectedItem().toString();

        if (maqSeleccionada == null || prodSeleccionado == null || fechaReserva.isEmpty() || fechaPrevista.isEmpty()) {
            Toast.makeText(this, "Maquinaria, productor y fechas son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Reserva reservaActualizada = new Reserva(reservaSeleccionadaId, maqSeleccionada.getId_maquinaria(), 
                prodSeleccionado.getId_productor(), fechaReserva, fechaPrevista, estado);
        if (db.actualizarReserva(reservaActualizada)) {
            Toast.makeText(this, "Reserva actualizada exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarReservas();
        } else {
            Toast.makeText(this, "Error al actualizar la reserva", Toast.LENGTH_SHORT).show();
        }
    }

    private void eliminarReserva() {
        if (reservaSeleccionadaId == -1) {
            Toast.makeText(this, "Seleccione una reserva para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.eliminarReserva(reservaSeleccionadaId)) {
            Toast.makeText(this, "Reserva eliminada exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarReservas();
        } else {
            Toast.makeText(this, "Error al eliminar la reserva", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        edtFechaReserva.setText("");
        edtFechaPrevistaInicio.setText("");
        spnEstadoReserva.setSelection(0);
        if (spnMaquinaria.getCount() > 0) spnMaquinaria.setSelection(0);
        if (spnProductor.getCount() > 0) spnProductor.setSelection(0);
        reservaSeleccionadaId = -1;
    }
}
