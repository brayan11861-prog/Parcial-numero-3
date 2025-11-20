package co.edu.poli.modelo;

public class Bus extends Vehiculo {
	private int numPasajeros;

	public Bus(String placa, String marca, String modelo, double capacidadCarga, int numPasajeros,
			Conductor conductor) {
		super(placa, marca, modelo, capacidadCarga, conductor);
		this.numPasajeros = numPasajeros;
	}

	// constructor simple para UI que delega al constructor simple de Vehiculo
	public Bus(String placa, Conductor conductor, String color) {
		super(placa, "Bus", conductor, color);
	}

	public int getNumPasajeros() {
		return numPasajeros;
	}

	public void setNumPasajeros(int numPasajeros) {
		this.numPasajeros = numPasajeros;
	}

	@Override
	public String toString() {
		return "Bus [" + super.toString() + ", Pasajeros: " + numPasajeros + "]";
	}
}
