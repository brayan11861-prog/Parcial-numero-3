package co.edu.poli.modelo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class RepositorioVehiculo {

	// ObservableList para que TableView pueda observar cambios
	private static final ObservableList<Vehiculo> lista = FXCollections.observableArrayList();

	public static ObservableList<Vehiculo> getListaObservable() {
		return lista;
	}

	// antigua API para compatibilidad con código que pedía Vehiculo[]
	public static Vehiculo[] getVehiculos() {
		return lista.toArray(new Vehiculo[0]);
	}

	public static void agregarVehiculo(Vehiculo v) {
		lista.add(v);
	}

	public static Vehiculo buscarPorPlaca(String placa) {
		if (placa == null)
			return null;
		for (Vehiculo v : lista) {
			if (v.getPlaca() != null && v.getPlaca().equalsIgnoreCase(placa))
				return v;
		}
		return null;
	}

	public static boolean eliminarVehiculo(String placa) {
		Vehiculo v = buscarPorPlaca(placa);
		if (v != null) {
			lista.remove(v);
			return true;
		}
		return false;
	}

	public static boolean modificarVehiculo(String placa, Vehiculo nuevo) {
		for (int i = 0; i < lista.size(); i++) {
			Vehiculo v = lista.get(i);
			if (v.getPlaca() != null && v.getPlaca().equalsIgnoreCase(placa)) {
				lista.set(i, nuevo);
				return true;
			}
		}
		return false;
	}

	public static void listarVehiculos() {
		if (lista.isEmpty()) {
			System.out.println("No hay vehículos registrados.");
			return;
		}
		int i = 1;
		for (Vehiculo v : lista) {
			System.out.println((i++) + ". " + v);
		}
	}
}
