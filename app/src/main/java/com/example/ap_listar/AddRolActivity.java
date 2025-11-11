package com.example.ap_listar;
package com.example.ap_listar;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
public class AddRolActivity extends AppCompatActivity {

    EditText edtNombreRol, edtDescripcionROl;
    Button btnGuardar;
    ListView lvRoles;
    BDSalar db; // helper
    ArrayAdapter<Rol> adapter;
    ArrayList<Rol> listaRolas;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_rol);

        edtDescripcionROl = findViewById(R.id.etDescipcionRol);
        edtNombreRol = findViewById((R.id.etNombreRol);
        lvRoles = findViewById(R.id.lvRoles);

        db = new BDSalar(this);

        cargarRoles();

        brn
    }
    private void cargarRoles(){
        lvRoles = db.obtenerRoles();
        adapter=new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                lvRoles);
        lvRoles.setAdapter(adapter);
    }

}
