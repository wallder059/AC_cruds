package com.example.ap_listar;


import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class BDSalar extends SQLiteOpenHelper {
    public BDSalar(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, "Salar.db", factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE roles("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "nombre TEXT UNIQUE NOT NULL,"+
                "descripcion TEXT)");

        db.execSQL("CREATE TABLE usuarios("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "nombre TEXT,"+
                "descripcion TEXT,"+
                "apellido TEXT,"+
                "correo TEXT UNIQUE,"+
                "contraseña TEXT,"+
                "telefono TEXT,"+
                "fecha_nac TEXT,"+
                "verificado INTEGER DEFAULT 0,"+
                "id_rol INTEGER,"+
                "FOREIGN KEY(id_roll) REFERENCES roles(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }
    public boolean insertarUsuario(String nombre, String apellido, String correo, String contraseña, String telefono, String fecha_nac,String verificado,String id_rol){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("apellido", apellido);
        valores.put("correo", correo);
        valores.put("contraseña", nombre);
        valores.put("nombre", nombre);
        valores.put("nombre", nombre);
        valores.put("nombre", nombre);

        long resultado =db.insert("usuarios",null,valores);
        db.close();
        return resultado != -1;
    }
    public boolean insertarRol(Rol rol){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", rol.getNombre());
        values.put("descripcion", rol.getDescripcion());

        long resultado = db.insert("roles", null, values );
        return resultado != -1;
    }
}
