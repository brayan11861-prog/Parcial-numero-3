package co.edu.poli.modelo;

import java.io.Serializable;

public class Vehiculo implements Serializable {

	// Campos "completos"
	protected String placa;
	protected String marca;
	protected String modelo;
	protected double capacidadCarga;
	protected Conductor conductor;
;

	// Campos "simples" para la UI
	protected String tipo; // "Bus" o "Camion" o vacío
	protected String color;

	// Constructor completo (compatible con Bus/Camion original)
	public Vehiculo(String placa, String marca, String modelo, double capacidadCarga, Conductor conductor) {
		this.placa = placa;
		this.marca = marca;
		this.modelo = modelo;
		this.capacidadCarga = capacidadCarga;
		this.conductor = conductor;
		this.tipo = "";
		this.color = "";
	}

	// Constructor simple (compatible con la versión UI)
	public Vehiculo(String placa, String tipo, Conductor conductor, String color) {
		this.placa = placa;
		this.tipo = tipo;
		this.conductor = conductor;
		this.color = color;
		this.marca = "";
		this.modelo = "";
		this.capacidadCarga = 0.0;
	}

	// Getters y setters
	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getCapacidadCarga() {
		return capacidadCarga;
	}

	public void setCapacidadCarga(double capacidadCarga) {
		this.capacidadCarga = capacidadCarga;
	}

	public Conductor getConductor() {
		return conductor;
	}

	public void setConductor(Conductor conductor) {
		this.conductor = conductor;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return placa + " - " + (tipo.isEmpty() ? marca + " " + modelo : tipo) + " - "
				+ (conductor != null ? conductor.getNombre() : "sin conductor") + " - " + color;
	}
}
