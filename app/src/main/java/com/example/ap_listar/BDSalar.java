package com.example.ap_listar;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class BDSalar extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "Salar.db";
    private static final int DATABASE_VERSION = 2; // Incrementado para actualizar esquema
    
    public BDSalar(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    public BDSalar(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name != null ? name : DATABASE_NAME, factory, version > 0 ? version : DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla Productor
        db.execSQL("CREATE TABLE productor(" +
                "id_productor INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "apellido TEXT NOT NULL," +
                "ci TEXT UNIQUE NOT NULL," +
                "telefono TEXT," +
                "direccion TEXT," +
                "tipo_productor TEXT NOT NULL CHECK(tipo_productor IN ('prestador', 'solicitante')))");

        // Tabla Maquinaria
        db.execSQL("CREATE TABLE maquinaria(" +
                "id_maquinaria INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre_maquinaria TEXT NOT NULL," +
                "marca TEXT," +
                "modelo TEXT," +
                "año INTEGER," +
                "estado TEXT DEFAULT 'Disponible'," +
                "precio_por_dia REAL NOT NULL," +
                "id_productor_propietario INTEGER NOT NULL," +
                "FOREIGN KEY(id_productor_propietario) REFERENCES productor(id_productor))");

        // Tabla Prestamo
        db.execSQL("CREATE TABLE prestamo(" +
                "id_prestamo INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_maquinaria INTEGER NOT NULL," +
                "id_solicitante INTEGER NOT NULL," +
                "fecha_inicio TEXT NOT NULL," +
                "fecha_fin TEXT," +
                "monto_total REAL NOT NULL," +
                "estado_prestamo TEXT DEFAULT 'Pendiente' CHECK(estado_prestamo IN ('Pendiente', 'En curso', 'Finalizado'))," +
                "FOREIGN KEY(id_maquinaria) REFERENCES maquinaria(id_maquinaria)," +
                "FOREIGN KEY(id_solicitante) REFERENCES productor(id_productor))");

        // Tabla Pago
        db.execSQL("CREATE TABLE pago(" +
                "id_pago INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_prestamo INTEGER NOT NULL," +
                "fecha_pago TEXT NOT NULL," +
                "monto_pagado REAL NOT NULL," +
                "metodo_pago TEXT," +
                "FOREIGN KEY(id_prestamo) REFERENCES prestamo(id_prestamo))");

        // Tabla Mantenimiento
        db.execSQL("CREATE TABLE mantenimiento(" +
                "id_mantenimiento INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_maquinaria INTEGER NOT NULL," +
                "descripcion_trabajo TEXT," +
                "fecha_mantenimiento TEXT NOT NULL," +
                "costo REAL," +
                "taller_responsable TEXT," +
                "FOREIGN KEY(id_maquinaria) REFERENCES maquinaria(id_maquinaria))");

        // Tabla Reserva
        db.execSQL("CREATE TABLE reserva(" +
                "id_reserva INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_maquinaria INTEGER NOT NULL," +
                "id_productor INTEGER NOT NULL," +
                "fecha_reserva TEXT NOT NULL," +
                "fecha_prevista_inicio TEXT NOT NULL," +
                "estado_reserva TEXT DEFAULT 'Pendiente' CHECK(estado_reserva IN ('Pendiente', 'Confirmada', 'Cancelada'))," +
                "FOREIGN KEY(id_maquinaria) REFERENCES maquinaria(id_maquinaria)," +
                "FOREIGN KEY(id_productor) REFERENCES productor(id_productor))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Eliminar todas las tablas antiguas
        db.execSQL("DROP TABLE IF EXISTS reserva");
        db.execSQL("DROP TABLE IF EXISTS mantenimiento");
        db.execSQL("DROP TABLE IF EXISTS pago");
        db.execSQL("DROP TABLE IF EXISTS prestamo");
        db.execSQL("DROP TABLE IF EXISTS maquinaria");
        db.execSQL("DROP TABLE IF EXISTS productor");
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }

    // ========== CRUD PRODUCTOR ==========
    
    public boolean insertarProductor(Productor productor) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", productor.getNombre());
        values.put("apellido", productor.getApellido());
        values.put("ci", productor.getCi());
        values.put("telefono", productor.getTelefono());
        values.put("direccion", productor.getDireccion());
        values.put("tipo_productor", productor.getTipo_productor());
        
        long resultado = db.insert("productor", null, values);
        db.close();
        return resultado != -1;
    }

    public Productor obtenerProductor(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("productor", null, "id_productor=?", new String[]{String.valueOf(id)}, null, null, null);
        Productor productor = null;
        if (cursor.moveToFirst()) {
            productor = new Productor(
                cursor.getInt(0),
                cursor.getString(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getString(4),
                cursor.getString(5),
                cursor.getString(6)
            );
        }
        cursor.close();
        db.close();
        return productor;
    }

    public ArrayList<Productor> obtenerTodosProductores() {
        ArrayList<Productor> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("productor", null, null, null, null, null, "nombre ASC");
        if (cursor.moveToFirst()) {
            do {
                Productor productor = new Productor(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6)
                );
                lista.add(productor);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean actualizarProductor(Productor productor) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", productor.getNombre());
        values.put("apellido", productor.getApellido());
        values.put("ci", productor.getCi());
        values.put("telefono", productor.getTelefono());
        values.put("direccion", productor.getDireccion());
        values.put("tipo_productor", productor.getTipo_productor());
        
        int resultado = db.update("productor", values, "id_productor=?", new String[]{String.valueOf(productor.getId_productor())});
        db.close();
        return resultado > 0;
    }

    public boolean eliminarProductor(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("productor", "id_productor=?", new String[]{String.valueOf(id)});
        db.close();
        return resultado > 0;
    }

    // ========== CRUD MAQUINARIA ==========
    
    public boolean insertarMaquinaria(Maquinaria maquinaria) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre_maquinaria", maquinaria.getNombre_maquinaria());
        values.put("marca", maquinaria.getMarca());
        values.put("modelo", maquinaria.getModelo());
        values.put("año", maquinaria.getAño());
        values.put("estado", maquinaria.getEstado());
        values.put("precio_por_dia", maquinaria.getPrecio_por_dia());
        values.put("id_productor_propietario", maquinaria.getId_productor_propietario());
        
        long resultado = db.insert("maquinaria", null, values);
        db.close();
        return resultado != -1;
    }

    public Maquinaria obtenerMaquinaria(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("maquinaria", null, "id_maquinaria=?", new String[]{String.valueOf(id)}, null, null, null);
        Maquinaria maquinaria = null;
        if (cursor.moveToFirst()) {
            maquinaria = new Maquinaria(
                cursor.getInt(0),
                cursor.getString(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getInt(4),
                cursor.getString(5),
                cursor.getDouble(6),
                cursor.getInt(7)
            );
        }
        cursor.close();
        db.close();
        return maquinaria;
    }

    public ArrayList<Maquinaria> obtenerTodasMaquinarias() {
        ArrayList<Maquinaria> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("maquinaria", null, null, null, null, null, "nombre_maquinaria ASC");
        if (cursor.moveToFirst()) {
            do {
                Maquinaria maquinaria = new Maquinaria(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4),
                    cursor.getString(5),
                    cursor.getDouble(6),
                    cursor.getInt(7)
                );
                lista.add(maquinaria);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean actualizarMaquinaria(Maquinaria maquinaria) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre_maquinaria", maquinaria.getNombre_maquinaria());
        values.put("marca", maquinaria.getMarca());
        values.put("modelo", maquinaria.getModelo());
        values.put("año", maquinaria.getAño());
        values.put("estado", maquinaria.getEstado());
        values.put("precio_por_dia", maquinaria.getPrecio_por_dia());
        values.put("id_productor_propietario", maquinaria.getId_productor_propietario());
        
        int resultado = db.update("maquinaria", values, "id_maquinaria=?", new String[]{String.valueOf(maquinaria.getId_maquinaria())});
        db.close();
        return resultado > 0;
    }

    public boolean eliminarMaquinaria(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("maquinaria", "id_maquinaria=?", new String[]{String.valueOf(id)});
        db.close();
        return resultado > 0;
    }

    // ========== CRUD PRESTAMO ==========
    
    public boolean insertarPrestamo(Prestamo prestamo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_maquinaria", prestamo.getId_maquinaria());
        values.put("id_solicitante", prestamo.getId_solicitante());
        values.put("fecha_inicio", prestamo.getFecha_inicio());
        values.put("fecha_fin", prestamo.getFecha_fin());
        values.put("monto_total", prestamo.getMonto_total());
        values.put("estado_prestamo", prestamo.getEstado_prestamo());
        
        long resultado = db.insert("prestamo", null, values);
        db.close();
        return resultado != -1;
    }

    public Prestamo obtenerPrestamo(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("prestamo", null, "id_prestamo=?", new String[]{String.valueOf(id)}, null, null, null);
        Prestamo prestamo = null;
        if (cursor.moveToFirst()) {
            prestamo = new Prestamo(
                cursor.getInt(0),
                cursor.getInt(1),
                cursor.getInt(2),
                cursor.getString(3),
                cursor.getString(4),
                cursor.getDouble(5),
                cursor.getString(6)
            );
        }
        cursor.close();
        db.close();
        return prestamo;
    }

    public ArrayList<Prestamo> obtenerTodosPrestamos() {
        ArrayList<Prestamo> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("prestamo", null, null, null, null, null, "fecha_inicio DESC");
        if (cursor.moveToFirst()) {
            do {
                Prestamo prestamo = new Prestamo(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getInt(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getDouble(5),
                    cursor.getString(6)
                );
                lista.add(prestamo);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean actualizarPrestamo(Prestamo prestamo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_maquinaria", prestamo.getId_maquinaria());
        values.put("id_solicitante", prestamo.getId_solicitante());
        values.put("fecha_inicio", prestamo.getFecha_inicio());
        values.put("fecha_fin", prestamo.getFecha_fin());
        values.put("monto_total", prestamo.getMonto_total());
        values.put("estado_prestamo", prestamo.getEstado_prestamo());
        
        int resultado = db.update("prestamo", values, "id_prestamo=?", new String[]{String.valueOf(prestamo.getId_prestamo())});
        db.close();
        return resultado > 0;
    }

    public boolean eliminarPrestamo(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("prestamo", "id_prestamo=?", new String[]{String.valueOf(id)});
        db.close();
        return resultado > 0;
    }

    // ========== CRUD PAGO ==========
    
    public boolean insertarPago(Pago pago) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_prestamo", pago.getId_prestamo());
        values.put("fecha_pago", pago.getFecha_pago());
        values.put("monto_pagado", pago.getMonto_pagado());
        values.put("metodo_pago", pago.getMetodo_pago());
        
        long resultado = db.insert("pago", null, values);
        db.close();
        return resultado != -1;
    }

    public Pago obtenerPago(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("pago", null, "id_pago=?", new String[]{String.valueOf(id)}, null, null, null);
        Pago pago = null;
        if (cursor.moveToFirst()) {
            pago = new Pago(
                cursor.getInt(0),
                cursor.getInt(1),
                cursor.getString(2),
                cursor.getDouble(3),
                cursor.getString(4)
            );
        }
        cursor.close();
        db.close();
        return pago;
    }

    public ArrayList<Pago> obtenerTodosPagos() {
        ArrayList<Pago> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("pago", null, null, null, null, null, "fecha_pago DESC");
        if (cursor.moveToFirst()) {
            do {
                Pago pago = new Pago(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getString(2),
                    cursor.getDouble(3),
                    cursor.getString(4)
                );
                lista.add(pago);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public ArrayList<Pago> obtenerPagosPorPrestamo(int id_prestamo) {
        ArrayList<Pago> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("pago", null, "id_prestamo=?", new String[]{String.valueOf(id_prestamo)}, null, null, "fecha_pago DESC");
        if (cursor.moveToFirst()) {
            do {
                Pago pago = new Pago(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getString(2),
                    cursor.getDouble(3),
                    cursor.getString(4)
                );
                lista.add(pago);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean actualizarPago(Pago pago) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_prestamo", pago.getId_prestamo());
        values.put("fecha_pago", pago.getFecha_pago());
        values.put("monto_pagado", pago.getMonto_pagado());
        values.put("metodo_pago", pago.getMetodo_pago());
        
        int resultado = db.update("pago", values, "id_pago=?", new String[]{String.valueOf(pago.getId_pago())});
        db.close();
        return resultado > 0;
    }

    public boolean eliminarPago(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("pago", "id_pago=?", new String[]{String.valueOf(id)});
        db.close();
        return resultado > 0;
    }

    // ========== CRUD MANTENIMIENTO ==========
    
    public boolean insertarMantenimiento(Mantenimiento mantenimiento) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_maquinaria", mantenimiento.getId_maquinaria());
        values.put("descripcion_trabajo", mantenimiento.getDescripcion_trabajo());
        values.put("fecha_mantenimiento", mantenimiento.getFecha_mantenimiento());
        values.put("costo", mantenimiento.getCosto());
        values.put("taller_responsable", mantenimiento.getTaller_responsable());
        
        long resultado = db.insert("mantenimiento", null, values);
        db.close();
        return resultado != -1;
    }

    public Mantenimiento obtenerMantenimiento(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("mantenimiento", null, "id_mantenimiento=?", new String[]{String.valueOf(id)}, null, null, null);
        Mantenimiento mantenimiento = null;
        if (cursor.moveToFirst()) {
            mantenimiento = new Mantenimiento(
                cursor.getInt(0),
                cursor.getInt(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getDouble(4),
                cursor.getString(5)
            );
        }
        cursor.close();
        db.close();
        return mantenimiento;
    }

    public ArrayList<Mantenimiento> obtenerTodosMantenimientos() {
        ArrayList<Mantenimiento> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("mantenimiento", null, null, null, null, null, "fecha_mantenimiento DESC");
        if (cursor.moveToFirst()) {
            do {
                Mantenimiento mantenimiento = new Mantenimiento(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getDouble(4),
                    cursor.getString(5)
                );
                lista.add(mantenimiento);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public ArrayList<Mantenimiento> obtenerMantenimientosPorMaquinaria(int id_maquinaria) {
        ArrayList<Mantenimiento> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("mantenimiento", null, "id_maquinaria=?", new String[]{String.valueOf(id_maquinaria)}, null, null, "fecha_mantenimiento DESC");
        if (cursor.moveToFirst()) {
            do {
                Mantenimiento mantenimiento = new Mantenimiento(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getDouble(4),
                    cursor.getString(5)
                );
                lista.add(mantenimiento);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean actualizarMantenimiento(Mantenimiento mantenimiento) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_maquinaria", mantenimiento.getId_maquinaria());
        values.put("descripcion_trabajo", mantenimiento.getDescripcion_trabajo());
        values.put("fecha_mantenimiento", mantenimiento.getFecha_mantenimiento());
        values.put("costo", mantenimiento.getCosto());
        values.put("taller_responsable", mantenimiento.getTaller_responsable());
        
        int resultado = db.update("mantenimiento", values, "id_mantenimiento=?", new String[]{String.valueOf(mantenimiento.getId_mantenimiento())});
        db.close();
        return resultado > 0;
    }

    public boolean eliminarMantenimiento(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("mantenimiento", "id_mantenimiento=?", new String[]{String.valueOf(id)});
        db.close();
        return resultado > 0;
    }

    // ========== CRUD RESERVA ==========
    
    public boolean insertarReserva(Reserva reserva) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_maquinaria", reserva.getId_maquinaria());
        values.put("id_productor", reserva.getId_productor());
        values.put("fecha_reserva", reserva.getFecha_reserva());
        values.put("fecha_prevista_inicio", reserva.getFecha_prevista_inicio());
        values.put("estado_reserva", reserva.getEstado_reserva());
        
        long resultado = db.insert("reserva", null, values);
        db.close();
        return resultado != -1;
    }

    public Reserva obtenerReserva(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("reserva", null, "id_reserva=?", new String[]{String.valueOf(id)}, null, null, null);
        Reserva reserva = null;
        if (cursor.moveToFirst()) {
            reserva = new Reserva(
                cursor.getInt(0),
                cursor.getInt(1),
                cursor.getInt(2),
                cursor.getString(3),
                cursor.getString(4),
                cursor.getString(5)
            );
        }
        cursor.close();
        db.close();
        return reserva;
    }

    public ArrayList<Reserva> obtenerTodasReservas() {
        ArrayList<Reserva> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("reserva", null, null, null, null, null, "fecha_prevista_inicio DESC");
        if (cursor.moveToFirst()) {
            do {
                Reserva reserva = new Reserva(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getInt(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5)
                );
                lista.add(reserva);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public boolean actualizarReserva(Reserva reserva) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_maquinaria", reserva.getId_maquinaria());
        values.put("id_productor", reserva.getId_productor());
        values.put("fecha_reserva", reserva.getFecha_reserva());
        values.put("fecha_prevista_inicio", reserva.getFecha_prevista_inicio());
        values.put("estado_reserva", reserva.getEstado_reserva());
        
        int resultado = db.update("reserva", values, "id_reserva=?", new String[]{String.valueOf(reserva.getId_reserva())});
        db.close();
        return resultado > 0;
    }

    public boolean eliminarReserva(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("reserva", "id_reserva=?", new String[]{String.valueOf(id)});
        db.close();
        return resultado > 0;
    }
}
