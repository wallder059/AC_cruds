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

public class GestionMaquinariaActivity extends AppCompatActivity {

    EditText edtNombreMaquinaria, edtMarca, edtModelo, edtAño, edtPrecioPorDia;
    Spinner spnEstado, spnProductorPropietario;
    Button btnGuardar, btnEditar, btnEliminar;
    RecyclerView rvMaquinarias;
    BDSalar db;
    MaquinariaAdapter adapter;
    ArrayList<Maquinaria> listaMaquinarias;
    ArrayList<Productor> listaProductores;
    int maquinariaSeleccionadaId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_maquinaria);

        edtNombreMaquinaria = findViewById(R.id.etNombreMaquinaria);
        edtMarca = findViewById(R.id.etMarca);
        edtModelo = findViewById(R.id.etModelo);
        edtAño = findViewById(R.id.etAño);
        edtPrecioPorDia = findViewById(R.id.etPrecioPorDia);
        spnEstado = findViewById(R.id.spnEstado);
        spnProductorPropietario = findViewById(R.id.spnProductorPropietario);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);
        rvMaquinarias = findViewById(R.id.rvMaquinarias);

        db = new BDSalar(this);
        listaMaquinarias = new ArrayList<>();
        listaProductores = new ArrayList<>();

        // Configurar RecyclerView
        rvMaquinarias.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MaquinariaAdapter(listaMaquinarias);
        rvMaquinarias.setAdapter(adapter);

        cargarEstados();
        cargarProductores();
        cargarMaquinarias();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarMaquinaria();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editarMaquinaria();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarMaquinaria();
            }
        });

        adapter.setOnItemClickListener(new MaquinariaAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, Maquinaria maquinaria) {
                maquinariaSeleccionadaId = maquinaria.getId_maquinaria();
                edtNombreMaquinaria.setText(maquinaria.getNombre_maquinaria());
                edtMarca.setText(maquinaria.getMarca());
                edtModelo.setText(maquinaria.getModelo());
                edtAño.setText(String.valueOf(maquinaria.getAño()));
                edtPrecioPorDia.setText(String.valueOf(maquinaria.getPrecio_por_dia()));
                
                // Seleccionar estado
                String estado = maquinaria.getEstado();
                if (estado != null) {
                    for (int i = 0; i < spnEstado.getCount(); i++) {
                        if (spnEstado.getItemAtPosition(i).toString().equals(estado)) {
                            spnEstado.setSelection(i);
                            break;
                        }
                    }
                }
                
                // Seleccionar productor propietario
                int idProductor = maquinaria.getId_productor_propietario();
                for (int i = 0; i < spnProductorPropietario.getCount(); i++) {
                    Productor productor = (Productor) spnProductorPropietario.getItemAtPosition(i);
                    if (productor.getId_productor() == idProductor) {
                        spnProductorPropietario.setSelection(i);
                        break;
                    }
                }
            }
        });
    }

    private void cargarEstados() {
        String[] estados = {"Disponible", "En mantenimiento", "Alquilada", "No disponible"};
        ArrayAdapter<String> adapterEstado = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, estados);
        adapterEstado.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnEstado.setAdapter(adapterEstado);
    }

    private void cargarProductores() {
        listaProductores = db.obtenerTodosProductores();
        ArrayAdapter<Productor> adapterProductor = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaProductores);
        adapterProductor.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnProductorPropietario.setAdapter(adapterProductor);
    }

    private void cargarMaquinarias() {
        listaMaquinarias = db.obtenerTodasMaquinarias();
        adapter.actualizarLista(listaMaquinarias);
    }

    private void guardarMaquinaria() {
        String nombre = edtNombreMaquinaria.getText().toString().trim();
        String marca = edtMarca.getText().toString().trim();
        String modelo = edtModelo.getText().toString().trim();
        String añoStr = edtAño.getText().toString().trim();
        String precioStr = edtPrecioPorDia.getText().toString().trim();
        String estado = spnEstado.getSelectedItem().toString();
        Productor productorSeleccionado = (Productor) spnProductorPropietario.getSelectedItem();

        if (nombre.isEmpty() || precioStr.isEmpty() || productorSeleccionado == null) {
            Toast.makeText(this, "Nombre, precio y productor propietario son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int año = 0;
        try {
            if (!añoStr.isEmpty()) {
                año = Integer.parseInt(añoStr);
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El año debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio = 0;
        try {
            precio = Double.parseDouble(precioStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El precio debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        Maquinaria nuevaMaquinaria = new Maquinaria(nombre, marca, modelo, año, estado, precio, productorSeleccionado.getId_productor());
        if (db.insertarMaquinaria(nuevaMaquinaria)) {
            Toast.makeText(this, "Maquinaria guardada exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarMaquinarias();
        } else {
            Toast.makeText(this, "Error al guardar la maquinaria", Toast.LENGTH_SHORT).show();
        }
    }

    private void editarMaquinaria() {
        if (maquinariaSeleccionadaId == -1) {
            Toast.makeText(this, "Seleccione una maquinaria para editar", Toast.LENGTH_SHORT).show();
            return;
        }

        String nombre = edtNombreMaquinaria.getText().toString().trim();
        String marca = edtMarca.getText().toString().trim();
        String modelo = edtModelo.getText().toString().trim();
        String añoStr = edtAño.getText().toString().trim();
        String precioStr = edtPrecioPorDia.getText().toString().trim();
        String estado = spnEstado.getSelectedItem().toString();
        Productor productorSeleccionado = (Productor) spnProductorPropietario.getSelectedItem();

        if (nombre.isEmpty() || precioStr.isEmpty() || productorSeleccionado == null) {
            Toast.makeText(this, "Nombre, precio y productor propietario son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int año = 0;
        try {
            if (!añoStr.isEmpty()) {
                año = Integer.parseInt(añoStr);
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El año debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio = 0;
        try {
            precio = Double.parseDouble(precioStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El precio debe ser un número válido", Toast.LENGTH_SHORT).show();
            return;
        }

        Maquinaria maquinariaActualizada = new Maquinaria(maquinariaSeleccionadaId, nombre, marca, modelo, año, estado, precio, productorSeleccionado.getId_productor());
        if (db.actualizarMaquinaria(maquinariaActualizada)) {
            Toast.makeText(this, "Maquinaria actualizada exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarMaquinarias();
        } else {
            Toast.makeText(this, "Error al actualizar la maquinaria", Toast.LENGTH_SHORT).show();
        }
    }

    private void eliminarMaquinaria() {
        if (maquinariaSeleccionadaId == -1) {
            Toast.makeText(this, "Seleccione una maquinaria para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.eliminarMaquinaria(maquinariaSeleccionadaId)) {
            Toast.makeText(this, "Maquinaria eliminada exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarMaquinarias();
        } else {
            Toast.makeText(this, "Error al eliminar la maquinaria", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        edtNombreMaquinaria.setText("");
        edtMarca.setText("");
        edtModelo.setText("");
        edtAño.setText("");
        edtPrecioPorDia.setText("");
        spnEstado.setSelection(0);
        if (spnProductorPropietario.getCount() > 0) {
            spnProductorPropietario.setSelection(0);
        }
        maquinariaSeleccionadaId = -1;
    }
}
