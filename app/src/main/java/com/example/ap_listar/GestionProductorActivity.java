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

public class GestionProductorActivity extends AppCompatActivity {

    EditText edtNombre, edtApellido, edtCi, edtTelefono, edtDireccion;
    Spinner spnTipoProductor;
    Button btnGuardar, btnEditar, btnEliminar;
    RecyclerView rvProductores;
    BDSalar db;
    ProductorAdapter adapter;
    ArrayList<Productor> listaProductores;
    int productorSeleccionadoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_productor);

        edtNombre = findViewById(R.id.etNombre);
        edtApellido = findViewById(R.id.etApellido);
        edtCi = findViewById(R.id.etCi);
        edtTelefono = findViewById(R.id.etTelefono);
        edtDireccion = findViewById(R.id.etDireccion);
        spnTipoProductor = findViewById(R.id.spnTipoProductor);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);
        rvProductores = findViewById(R.id.rvProductores);

        db = new BDSalar(this);
        listaProductores = new ArrayList<>();

        // Configurar RecyclerView
        rvProductores.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductorAdapter(listaProductores);
        rvProductores.setAdapter(adapter);

        cargarTipoProductor();
        cargarProductores();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarProductor();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editarProductor();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarProductor();
            }
        });

        adapter.setOnItemClickListener(new ProductorAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, Productor productor) {
                productorSeleccionadoId = productor.getId_productor();
                edtNombre.setText(productor.getNombre());
                edtApellido.setText(productor.getApellido());
                edtCi.setText(productor.getCi());
                edtTelefono.setText(productor.getTelefono());
                edtDireccion.setText(productor.getDireccion());
                
                // Seleccionar el tipo de productor en el spinner
                String tipo = productor.getTipo_productor();
                if (tipo != null) {
                    for (int i = 0; i < spnTipoProductor.getCount(); i++) {
                        if (spnTipoProductor.getItemAtPosition(i).toString().equals(tipo)) {
                            spnTipoProductor.setSelection(i);
                            break;
                        }
                    }
                }
            }
        });
    }

    private void cargarTipoProductor() {
        String[] tipos = {"prestador", "solicitante"};
        ArrayAdapter<String> adapterTipo = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, tipos);
        adapterTipo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnTipoProductor.setAdapter(adapterTipo);
    }

    private void cargarProductores() {
        listaProductores = db.obtenerTodosProductores();
        adapter.actualizarLista(listaProductores);
    }

    private void guardarProductor() {
        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String ci = edtCi.getText().toString().trim();
        String telefono = edtTelefono.getText().toString().trim();
        String direccion = edtDireccion.getText().toString().trim();
        String tipoProductor = spnTipoProductor.getSelectedItem().toString();

        if (nombre.isEmpty() || apellido.isEmpty() || ci.isEmpty()) {
            Toast.makeText(this, "Nombre, apellido y CI son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Productor nuevoProductor = new Productor(nombre, apellido, ci, telefono, direccion, tipoProductor);
        if (db.insertarProductor(nuevoProductor)) {
            Toast.makeText(this, "Productor guardado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarProductores();
        } else {
            Toast.makeText(this, "Error al guardar el productor. Verifique que el CI no esté duplicado", Toast.LENGTH_SHORT).show();
        }
    }

    private void editarProductor() {
        if (productorSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un productor para editar", Toast.LENGTH_SHORT).show();
            return;
        }

        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String ci = edtCi.getText().toString().trim();
        String telefono = edtTelefono.getText().toString().trim();
        String direccion = edtDireccion.getText().toString().trim();
        String tipoProductor = spnTipoProductor.getSelectedItem().toString();

        if (nombre.isEmpty() || apellido.isEmpty() || ci.isEmpty()) {
            Toast.makeText(this, "Nombre, apellido y CI son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Productor productorActualizado = new Productor(productorSeleccionadoId, nombre, apellido, ci, telefono, direccion, tipoProductor);
        if (db.actualizarProductor(productorActualizado)) {
            Toast.makeText(this, "Productor actualizado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarProductores();
        } else {
            Toast.makeText(this, "Error al actualizar el productor", Toast.LENGTH_SHORT).show();
        }
    }

    private void eliminarProductor() {
        if (productorSeleccionadoId == -1) {
            Toast.makeText(this, "Seleccione un productor para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.eliminarProductor(productorSeleccionadoId)) {
            Toast.makeText(this, "Productor eliminado exitosamente", Toast.LENGTH_SHORT).show();
            limpiarCampos();
            cargarProductores();
        } else {
            Toast.makeText(this, "Error al eliminar el productor", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        edtNombre.setText("");
        edtApellido.setText("");
        edtCi.setText("");
        edtTelefono.setText("");
        edtDireccion.setText("");
        spnTipoProductor.setSelection(0);
        productorSeleccionadoId = -1;
    }
}
