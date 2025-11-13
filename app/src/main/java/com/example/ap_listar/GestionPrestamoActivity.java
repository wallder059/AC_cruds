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

public class GestionPrestamoActivity extends AppCompatActivity {

    Spinner spnMaquinaria, spnSolicitante, spnEstadoPrestamo;
    EditText edtFechaInicio, edtFechaFin, edtMontoTotal;
    Button btnGuardar, btnEditar, btnEliminar;
    RecyclerView rvPrestamos;
    BDSalar db;
    PrestamoAdapter adapter;
    ArrayList<Prestamo> listaPrestamos;
    ArrayList<Maquinaria> listaMaquinarias;
    ArrayList<Productor> listaProductores;
    int prestamoSeleccionadoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_prestamo);

        spnMaquinaria = findViewById(R.id.spnMaquinaria);
        spnSolicitante = findViewById(R.id.spnSolicitante);
        spnEstadoPrestamo = findViewById(R.id.spnEstadoPrestamo);
        edtFechaInicio = findViewById(R.id.etFechaInicio);
        edtFechaFin = findViewById(R.id.etFechaFin);
        edtMontoTotal = findViewById(R.id.etMontoTotal);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);
        rvPrestamos = findViewById(R.id.rvPrestamos);

        db = new BDSalar(this);
        listaPrestamos = new ArrayList<>();
        listaMaquinarias = new ArrayList<>();
        listaProductores = new ArrayList<>();

        rvPrestamos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PrestamoAdapter(listaPrestamos);
        rvPrestamos.setAdapter(adapter);

        cargarEstadosPrestamo();
        cargarMaquinarias();
        cargarProductores();
        cargarPrestamos();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarPrestamo();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editarPrestamo();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarPrestamo();
            }
        });

        adapter.setOnItemClickListener(new PrestamoAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, Prestamo prestamo) {
                prestamoSeleccionadoId = prestamo.getId_prestamo();
                edtFechaInicio.setText(prestamo.getFecha_inicio());
                edtFechaFin.setText(prestamo.getFecha_fin());
                edtMontoTotal.setText(String.valueOf(prestamo.getMonto_total()));
                
                // Seleccionar maquinaria
                int idMaquinaria = prestamo.getId_maquinaria();
                for (int i = 0; i < spnMaquinaria.getCount(); i++) {
                    Maquinaria maq = (Maquinaria) spnMaquinaria.getItemAtPosition(i);
                    if (maq.getId_maquinaria() == idMaquinaria) {
                        spnMaquinaria.setSelection(i);
                        break;
                    }
                }
                
                // Seleccionar solicitante
                int idSolicitante = prestamo.getId_solicitante();
                for (int i = 0; i < spnSolicitante.getCount(); i++) {
                    Productor prod = (Productor) spnSolicitante.getItemAtPosition(i);
                    if (prod.getId_productor() == idSolicitante) {
                        spnSolicitante.setSelection(i);
                        break;
                    }
                }
                
                // Seleccionar estado
                String estado = prestamo.getEstado_prestamo();
                if (estado != null) {
                    for (int i = 0; i < spnEstadoPrestamo.getCount(); i++) {
                        if (spnEstadoPrestamo.getItemAtPosition(i).toString().equals(estado)) {
                            spnEstadoPrestamo.setSelection(i);
                            break;
                        }
                    }
                }
            }
        });
    }

    private void cargarEstadosPrestamo() {
        String[] estados = {"Pendiente", "En curso", "Finalizado"};
        ArrayAdapter<String> adapterEstado = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, estados);
        adapterEstado.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnEstadoPrestamo.setAdapter(adapterEstado);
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
        spnSolicitante.setAdapter(adapterProd);
    }

    private void cargarPrestamos() {
        listaPrestamos = db.obtenerTodosPrestamos();
        adapter.actualizarLista(listaPrestamos);
    }

    private void guardarPrestamo() {
        Maquinaria maqSeleccionada = (Maquinaria) spnMaquinaria.getSelectedItem();
        Productor prodSeleccionado = (Productor) spnSolicitante.getSelectedItem();
        String fechaInicio = edtFechaInicio.getText().toString().trim();
        String fechaFin = edtFechaFin.getText().toString().trim();
        String montoStr = edtMontoTotal.getText().toString().trim();
        String estado = spnEstadoPrestamo.getSelectedItem().toString();

        if (maqSeleccionada == null || prodSeleccionado == null || fechaInicio.isEmpty() || montoStr.isEmpty()) {
            Toast.makeText(this, "Maquinaria, solicitante, fecha inicio y monto son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        double monto = 0;
        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El monto debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        Prestamo nuevoPrestamo = new Prestamo(maqSeleccionada.getId_maquinaria(), prodSeleccionado.getId_productor(), 
                fechaInicio, fechaFin, monto, estado);
        if (db.insertarPrestamo(nuevoPrestamo)) {
            Toast.makeText(this, "Préstamo guardado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarPrestamos();
        } else {
            Toast.makeText(this, "Error al guardar el préstamo", Toast.LENGTH_SHORT).show();
        }
    }

    private void editarPrestamo() {
        if (prestamoSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un préstamo para editar", Toast.LENGTH_SHORT).show();
            return;
        }

        Maquinaria maqSeleccionada = (Maquinaria) spnMaquinaria.getSelectedItem();
        Productor prodSeleccionado = (Productor) spnSolicitante.getSelectedItem();
        String fechaInicio = edtFechaInicio.getText().toString().trim();
        String fechaFin = edtFechaFin.getText().toString().trim();
        String montoStr = edtMontoTotal.getText().toString().trim();
        String estado = spnEstadoPrestamo.getSelectedItem().toString();

        if (maqSeleccionada == null || prodSeleccionado == null || fechaInicio.isEmpty() || montoStr.isEmpty()) {
            Toast.makeText(this, "Maquinaria, solicitante, fecha inicio y monto son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        double monto = 0;
        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El monto debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        Prestamo prestamoActualizado = new Prestamo(prestamoSeleccionadoId, maqSeleccionada.getId_maquinaria(), 
                prodSeleccionado.getId_productor(), fechaInicio, fechaFin, monto, estado);
        if (db.actualizarPrestamo(prestamoActualizado)) {
            Toast.makeText(this, "Préstamo actualizado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarPrestamos();
        } else {
            Toast.makeText(this, "Error al actualizar el préstamo", Toast.LENGTH_SHORT).show();
        }
    }

    private void eliminarPrestamo() {
        if (prestamoSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un préstamo para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.eliminarPrestamo(prestamoSeleccionadoId)) {
            Toast.makeText(this, "Préstamo eliminado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarPrestamos();
        } else {
            Toast.makeText(this, "Error al eliminar el préstamo", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        edtFechaInicio.setText("");
        edtFechaFin.setText("");
        edtMontoTotal.setText("");
        spnEstadoPrestamo.setSelection(0);
        if (spnMaquinaria.getCount() > 0) spnMaquinaria.setSelection(0);
        if (spnSolicitante.getCount() > 0) spnSolicitante.setSelection(0);
        prestamoSeleccionadoId = -1;
    }
}
