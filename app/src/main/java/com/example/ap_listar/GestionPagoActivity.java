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

public class GestionPagoActivity extends AppCompatActivity {

    Spinner spnPrestamo, spnMetodoPago;
    EditText edtFechaPago, edtMontoPagado;
    Button btnGuardar, btnEditar, btnEliminar;
    RecyclerView rvPagos;
    BDSalar db;
    PagoAdapter adapter;
    ArrayList<Pago> listaPagos;
    ArrayList<Prestamo> listaPrestamos;
    int pagoSeleccionadoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_pago);

        spnPrestamo = findViewById(R.id.spnPrestamo);
        spnMetodoPago = findViewById(R.id.spnMetodoPago);
        edtFechaPago = findViewById(R.id.etFechaPago);
        edtMontoPagado = findViewById(R.id.etMontoPagado);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);
        rvPagos = findViewById(R.id.rvPagos);

        db = new BDSalar(this);
        listaPagos = new ArrayList<>();
        listaPrestamos = new ArrayList<>();

        rvPagos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PagoAdapter(listaPagos);
        rvPagos.setAdapter(adapter);

        cargarMetodosPago();
        cargarPrestamos();
        cargarPagos();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarPago();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editarPago();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarPago();
            }
        });

        adapter.setOnItemClickListener(new PagoAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, Pago pago) {
                pagoSeleccionadoId = pago.getId_pago();
                edtFechaPago.setText(pago.getFecha_pago());
                edtMontoPagado.setText(String.valueOf(pago.getMonto_pagado()));
                
                // Seleccionar préstamo
                int idPrestamo = pago.getId_prestamo();
                for (int i = 0; i < spnPrestamo.getCount(); i++) {
                    Prestamo prest = (Prestamo) spnPrestamo.getItemAtPosition(i);
                    if (prest.getId_prestamo() == idPrestamo) {
                        spnPrestamo.setSelection(i);
                        break;
                    }
                }
                
                // Seleccionar método de pago
                String metodo = pago.getMetodo_pago();
                if (metodo != null) {
                    for (int i = 0; i < spnMetodoPago.getCount(); i++) {
                        if (spnMetodoPago.getItemAtPosition(i).toString().equals(metodo)) {
                            spnMetodoPago.setSelection(i);
                            break;
                        }
                    }
                }
            }
        });
    }

    private void cargarMetodosPago() {
        String[] metodos = {"Efectivo", "Transferencia", "QR", "Tarjeta", "Cheque"};
        ArrayAdapter<String> adapterMetodo = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, metodos);
        adapterMetodo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnMetodoPago.setAdapter(adapterMetodo);
    }

    private void cargarPrestamos() {
        listaPrestamos = db.obtenerTodosPrestamos();
        ArrayAdapter<Prestamo> adapterPrest = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaPrestamos);
        adapterPrest.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnPrestamo.setAdapter(adapterPrest);
    }

    private void cargarPagos() {
        listaPagos = db.obtenerTodosPagos();
        adapter.actualizarLista(listaPagos);
    }

    private void guardarPago() {
        Prestamo prestamoSeleccionado = (Prestamo) spnPrestamo.getSelectedItem();
        String fechaPago = edtFechaPago.getText().toString().trim();
        String montoStr = edtMontoPagado.getText().toString().trim();
        String metodoPago = spnMetodoPago.getSelectedItem().toString();

        if (prestamoSeleccionado == null || fechaPago.isEmpty() || montoStr.isEmpty()) {
            Toast.makeText(this, "Préstamo, fecha y monto son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        double monto = 0;
        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El monto debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        Pago nuevoPago = new Pago(prestamoSeleccionado.getId_prestamo(), fechaPago, monto, metodoPago);
        if (db.insertarPago(nuevoPago)) {
            Toast.makeText(this, "Pago guardado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarPagos();
        } else {
            Toast.makeText(this, "Error al guardar el pago", Toast.LENGTH_SHORT).show();
        }
    }

    private void editarPago() {
        if (pagoSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un pago para editar", Toast.LENGTH_SHORT).show();
            return;
        }

        Prestamo prestamoSeleccionado = (Prestamo) spnPrestamo.getSelectedItem();
        String fechaPago = edtFechaPago.getText().toString().trim();
        String montoStr = edtMontoPagado.getText().toString().trim();
        String metodoPago = spnMetodoPago.getSelectedItem().toString();

        if (prestamoSeleccionado == null || fechaPago.isEmpty() || montoStr.isEmpty()) {
            Toast.makeText(this, "Préstamo, fecha y monto son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        double monto = 0;
        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El monto debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        Pago pagoActualizado = new Pago(pagoSeleccionadoId, prestamoSeleccionado.getId_prestamo(), fechaPago, monto, metodoPago);
        if (db.actualizarPago(pagoActualizado)) {
            Toast.makeText(this, "Pago actualizado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarPagos();
        } else {
            Toast.makeText(this, "Error al actualizar el pago", Toast.LENGTH_SHORT).show();
        }
    }

    private void eliminarPago() {
        if (pagoSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un pago para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.eliminarPago(pagoSeleccionadoId)) {
            Toast.makeText(this, "Pago eliminado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarPagos();
        } else {
            Toast.makeText(this, "Error al eliminar el pago", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        edtFechaPago.setText("");
        edtMontoPagado.setText("");
        spnMetodoPago.setSelection(0);
        if (spnPrestamo.getCount() > 0) spnPrestamo.setSelection(0);
        pagoSeleccionadoId = -1;
    }
}
