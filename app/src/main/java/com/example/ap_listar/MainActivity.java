package com.example.ap_listar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnGestionarProductor, btnGestionarMaquinaria, btnGestionarPrestamo;
    Button btnGestionarPago, btnGestionarMantenimiento, btnGestionarReserva;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnGestionarProductor = findViewById(R.id.btnGestionarProductor);
        btnGestionarMaquinaria = findViewById(R.id.btnGestionarMaquinaria);
        btnGestionarPrestamo = findViewById(R.id.btnGestionarPrestamo);
        btnGestionarPago = findViewById(R.id.btnGestionarPago);
        btnGestionarMantenimiento = findViewById(R.id.btnGestionarMantenimiento);
        btnGestionarReserva = findViewById(R.id.btnGestionarReserva);

        btnGestionarProductor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GestionProductorActivity.class);
                startActivity(intent);
            }
        });

        btnGestionarMaquinaria.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GestionMaquinariaActivity.class);
                startActivity(intent);
            }
        });

        btnGestionarPrestamo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GestionPrestamoActivity.class);
                startActivity(intent);
            }
        });

        btnGestionarPago.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GestionPagoActivity.class);
                startActivity(intent);
            }
        });

        btnGestionarMantenimiento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GestionMantenimientoActivity.class);
                startActivity(intent);
            }
        });

        btnGestionarReserva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GestionReservaActivity.class);
                startActivity(intent);
            }
        });
    }
}