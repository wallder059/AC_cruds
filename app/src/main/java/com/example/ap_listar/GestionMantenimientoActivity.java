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

public class GestionMantenimientoActivity extends AppCompatActivity {

    Spinner spnMaquinaria;
    EditText edtDescripcionTrabajo, edtFechaMantenimiento, edtCosto, edtTallerResponsable;
    Button btnGuardar, btnEditar, btnEliminar;
    RecyclerView rvMantenimientos;
    BDSalar db;
    MantenimientoAdapter adapter;
    ArrayList<Mantenimiento> listaMantenimientos;
    ArrayList<Maquinaria> listaMaquinarias;
    int mantenimientoSeleccionadoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_mantenimiento);

        spnMaquinaria = findViewById(R.id.spnMaquinaria);
        edtDescripcionTrabajo = findViewById(R.id.etDescripcionTrabajo);
        edtFechaMantenimiento = findViewById(R.id.etFechaMantenimiento);
        edtCosto = findViewById(R.id.etCosto);
        edtTallerResponsable = findViewById(R.id.etTallerResponsable);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);
        rvMantenimientos = findViewById(R.id.rvMantenimientos);

        db = new BDSalar(this);
        listaMantenimientos = new ArrayList<>();
        listaMaquinarias = new ArrayList<>();

        rvMantenimientos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MantenimientoAdapter(listaMantenimientos);
        rvMantenimientos.setAdapter(adapter);

        cargarMaquinarias();
        cargarMantenimientos();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarMantenimiento();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editarMantenimiento();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarMantenimiento();
            }
        });

        adapter.setOnItemClickListener(new MantenimientoAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, Mantenimiento mantenimiento) {
                mantenimientoSeleccionadoId = mantenimiento.getId_mantenimiento();
                edtDescripcionTrabajo.setText(mantenimiento.getDescripcion_trabajo());
                edtFechaMantenimiento.setText(mantenimiento.getFecha_mantenimiento());
                edtCosto.setText(String.valueOf(mantenimiento.getCosto()));
                edtTallerResponsable.setText(mantenimiento.getTaller_responsable());
                
                // Seleccionar maquinaria
                int idMaquinaria = mantenimiento.getId_maquinaria();
                for (int i = 0; i < spnMaquinaria.getCount(); i++) {
                    Maquinaria maq = (Maquinaria) spnMaquinaria.getItemAtPosition(i);
                    if (maq.getId_maquinaria() == idMaquinaria) {
                        spnMaquinaria.setSelection(i);
                        break;
                    }
                }
            }
        });
    }

    private void cargarMaquinarias() {
        listaMaquinarias = db.obtenerTodasMaquinarias();
        ArrayAdapter<Maquinaria> adapterMaq = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaMaquinarias);
        adapterMaq.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnMaquinaria.setAdapter(adapterMaq);
    }

    private void cargarMantenimientos() {
        listaMantenimientos = db.obtenerTodosMantenimientos();
        adapter.actualizarLista(listaMantenimientos);
    }

    private void guardarMantenimiento() {
        Maquinaria maqSeleccionada = (Maquinaria) spnMaquinaria.getSelectedItem();
        String descripcion = edtDescripcionTrabajo.getText().toString().trim();
        String fecha = edtFechaMantenimiento.getText().toString().trim();
        String costoStr = edtCosto.getText().toString().trim();
        String taller = edtTallerResponsable.getText().toString().trim();

        if (maqSeleccionada == null || fecha.isEmpty()) {
            Toast.makeText(this, "Maquinaria y fecha son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        double costo = 0;
        if (!costoStr.isEmpty()) {
            try {
                costo = Double.parseDouble(costoStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "El costo debe ser un número válido", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        Mantenimiento nuevoMantenimiento = new Mantenimiento(maqSeleccionada.getId_maquinaria(), descripcion, fecha, costo, taller);
        if (db.insertarMantenimiento(nuevoMantenimiento)) {
            Toast.makeText(this, "Mantenimiento guardado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarMantenimientos();
        } else {
            Toast.makeText(this, "Error al guardar el mantenimiento", Toast.LENGTH_SHORT).show();
        }
    }

    private void editarMantenimiento() {
        if (mantenimientoSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un mantenimiento para editar", Toast.LENGTH_SHORT).show();
            return;
        }

        Maquinaria maqSeleccionada = (Maquinaria) spnMaquinaria.getSelectedItem();
        String descripcion = edtDescripcionTrabajo.getText().toString().trim();
        String fecha = edtFechaMantenimiento.getText().toString().trim();
        String costoStr = edtCosto.getText().toString().trim();
        String taller = edtTallerResponsable.getText().toString().trim();

        if (maqSeleccionada == null || fecha.isEmpty()) {
            Toast.makeText(this, "Maquinaria y fecha son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        double costo = 0;
        if (!costoStr.isEmpty()) {
            try {
                costo = Double.parseDouble(costoStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "El costo debe ser un número válido", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        Mantenimiento mantenimientoActualizado = new Mantenimiento(mantenimientoSeleccionadoId, maqSeleccionada.getId_maquinaria(), 
                descripcion, fecha, costo, taller);
        if (db.actualizarMantenimiento(mantenimientoActualizado)) {
            Toast.makeText(this, "Mantenimiento actualizado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarMantenimientos();
        } else {
            Toast.makeText(this, "Error al actualizar el mantenimiento", Toast.LENGTH_SHORT).show();
        }
    }

    private void eliminarMantenimiento() {
        if (mantenimientoSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un mantenimiento para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.eliminarMantenimiento(mantenimientoSeleccionadoId)) {
            Toast.makeText(this, "Mantenimiento eliminado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarMantenimientos();
        } else {
            Toast.makeText(this, "Error al eliminar el mantenimiento", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        edtDescripcionTrabajo.setText("");
        edtFechaMantenimiento.setText("");
        edtCosto.setText("");
        edtTallerResponsable.setText("");
        if (spnMaquinaria.getCount() > 0) spnMaquinaria.setSelection(0);
        mantenimientoSeleccionadoId = -1;
    }
}
