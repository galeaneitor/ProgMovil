package com.incade.myapplication;

public class Auto {
    private int id;
    private String marca;
    private String modelo;
    private int anio;
    private String motor;
    private double precio;

    public Auto(int id, String marca, String modelo, int anio, String motor, double precio) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.motor = motor;
        this.precio = precio;
    }

    // Getters
    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnio() { return anio; }
    public String getMotor() { return motor; }
    public double getPrecio() { return precio; }
}