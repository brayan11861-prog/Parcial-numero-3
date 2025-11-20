package co.edu.poli.modelo;

public class VehiculoUI {

    private String placa;
    private String conductor;
    private String color;
    private String tipo;

    public VehiculoUI(String placa, String conductor, String color, String tipo) {
        this.placa = placa;
        this.conductor = conductor;
        this.color = color;
        this.tipo = tipo;
    }

    // GETTERS — NECESARIOS PARA LA TABLA
    public String getPlaca() {
        return placa;
    }

    public String getConductor() {
        return conductor;
    }

    public String getColor() {
        return color;
    }

    public String getTipo() {
        return tipo;
    }

    // SETTERS — NECESARIOS PARA EDITAR
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setConductor(String conductor) {
        this.conductor = conductor;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
