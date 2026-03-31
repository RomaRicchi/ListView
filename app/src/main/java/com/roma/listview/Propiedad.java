package com.roma.listview;

public class Propiedad {
    private String nombre;
    private double precio;
    private int imagenResId; // Usaremos recursos locales para simplificar como estudiante

    public Propiedad(String nombre, double precio, int imagenResId) {
        this.nombre = nombre;
        this.precio = precio;
        this.imagenResId = imagenResId;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getImagenResId() {
        return imagenResId;
    }
}
