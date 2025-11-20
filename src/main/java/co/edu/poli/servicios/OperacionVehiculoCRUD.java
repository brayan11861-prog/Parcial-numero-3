package co.edu.poli.servicios;

import co.edu.poli.modelo.Vehiculo;

public interface OperacionVehiculoCRUD {
	boolean create(Vehiculo v);

	Vehiculo read(String placa);

	boolean update(String placa, Vehiculo nuevoVehiculo);

	boolean delete(String placa);

	void listar();
}
