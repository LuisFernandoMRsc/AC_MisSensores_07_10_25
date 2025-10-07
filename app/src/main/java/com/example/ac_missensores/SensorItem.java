package com.example.ac_missensores;

public class SensorItem {
    private String nombre;
    private String fabricante;
    private String tipo;
    private int version;

    public SensorItem(String nombre, String fabricante, String tipo, int version) {
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.tipo = tipo;
        this.version = version;
    }

    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public String getTipo() { return tipo; }
    public int getVersion() { return version; }
}
