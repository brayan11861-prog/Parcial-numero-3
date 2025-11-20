package co.edu.poli.modelo;

public class Camion extends Vehiculo {
	private String tipoMercancia;

	public Camion(String placa, String marca, String modelo, double capacidadCarga, String tipoMercancia,
			Conductor conductor) {
		super(placa, marca, modelo, capacidadCarga, conductor);
		this.tipoMercancia = tipoMercancia;
	}

	// constructor simple para UI
	public Camion(String placa, Conductor conductor, String color) {
		super(placa, "Camion", conductor, color);
		this.tipoMercancia = "";
	}

	public String getTipoMercancia() {
		return tipoMercancia;
	}

	public void setTipoMercancia(String tipoMercancia) {
		this.tipoMercancia = tipoMercancia;
	}

	@Override
	public String toString() {
		return "Camión [" + super.toString() + ", Tipo: " + tipoMercancia + "]";
	}
}
