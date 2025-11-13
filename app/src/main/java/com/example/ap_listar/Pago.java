package com.example.ap_listar;

public class Pago {
    private int id_pago;
    private int id_prestamo;
    private String fecha_pago;
    private double monto_pagado;
    private String metodo_pago; // Efectivo, transferencia, QR, etc.

    public Pago() {}

    public Pago(int id_prestamo, String fecha_pago, double monto_pagado, String metodo_pago) {
        this.id_prestamo = id_prestamo;
        this.fecha_pago = fecha_pago;
        this.monto_pagado = monto_pagado;
        this.metodo_pago = metodo_pago;
    }

    public Pago(int id_pago, int id_prestamo, String fecha_pago, double monto_pagado, String metodo_pago) {
        this.id_pago = id_pago;
        this.id_prestamo = id_prestamo;
        this.fecha_pago = fecha_pago;
        this.monto_pagado = monto_pagado;
        this.metodo_pago = metodo_pago;
    }

    // Getters y Setters
    public int getId_pago() { return id_pago; }
    public void setId_pago(int id_pago) { this.id_pago = id_pago; }

    public int getId_prestamo() { return id_prestamo; }
    public void setId_prestamo(int id_prestamo) { this.id_prestamo = id_prestamo; }

    public String getFecha_pago() { return fecha_pago; }
    public void setFecha_pago(String fecha_pago) { this.fecha_pago = fecha_pago; }

    public double getMonto_pagado() { return monto_pagado; }
    public void setMonto_pagado(double monto_pagado) { this.monto_pagado = monto_pagado; }

    public String getMetodo_pago() { return metodo_pago; }
    public void setMetodo_pago(String metodo_pago) { this.metodo_pago = metodo_pago; }

    @Override
    public String toString() {
        return "Pago: Bs. " + monto_pagado + " - " + metodo_pago + " (" + fecha_pago + ")";
    }
}

