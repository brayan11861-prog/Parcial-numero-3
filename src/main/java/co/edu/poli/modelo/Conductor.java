package co.edu.poli.modelo;

import java.io.Serializable;

public class Conductor implements Serializable {
    private int id;
    private String nombre;
    private String licencia;

    public Conductor() {}

    // constructor simple usado por UI/controller
    public Conductor(String nombre) {
        this.id = 0;
        this.nombre = nombre;
        this.licencia = "N/A";
    }

    public Conductor(int id, String nombre, String licencia) {
        this.id = id;
        this.nombre = nombre;
        this.licencia = licencia;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getLicencia() { return licencia; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; } // importante
    public void setLicencia(String licencia) { this.licencia = licencia; }

    @Override
    public String toString() {
        return nombre;
    }
}

