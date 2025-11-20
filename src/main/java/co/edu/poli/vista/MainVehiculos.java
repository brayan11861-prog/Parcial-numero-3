package co.edu.poli.vista;

import java.util.InputMismatchException;
import java.util.Scanner;

import co.edu.poli.modelo.Bus;
import co.edu.poli.modelo.Camion;
import co.edu.poli.modelo.Conductor;
import co.edu.poli.modelo.Vehiculo;
import co.edu.poli.servicios.ImplementacionVehiculoCRUD;
import co.edu.poli.servicios.OperacionVehiculoCRUD;

public class MainVehiculos {
	
	private static Scanner sc = new Scanner(System.in);
	private static OperacionVehiculoCRUD servicio = new ImplementacionVehiculoCRUD();
	public static void main(String[] args) {
	

		int opcion = -1;

		do {
			mostrarMenu();

			try {
				System.out.print("Seleccione una opción: ");
				opcion = sc.nextInt();
				sc.nextLine(); // limpiar buffer

				switch (opcion) {
				case 1:
					crearVehiculo();
					break;
				case 2:
					listarVehiculos();
					break;
				case 3:
					buscarVehiculo();
					break;
				case 4:
					editarVehiculo();
					break;
				case 5:
					eliminarVehiculo();
					break;
				case 0:
					System.out.println("👋 Saliendo del programa de vehículos...");
					break;
				default:
					System.out.println("❌ Opción inválida. Intente nuevamente.");
					break;
				}

			} catch (InputMismatchException e) {
				System.out.println("⚠️ Ingrese un número válido.");
				sc.nextLine(); // limpiar entrada errónea
			}

		} while (opcion != 0);

		sc.close();
	}

	// resto de métodos: mostrarMenu, crearVehiculo, listarVehiculos,
	// buscarVehiculo, editarVehiculo, eliminarVehiculo...


	private static void mostrarMenu() {
		System.out.println("\n===== 🚌 CRUD DE VEHÍCULOS 🚚 =====");
		System.out.println("1. Registrar vehículo (Bus / Camión)");
		System.out.println("2. Listar vehículos");
		System.out.println("3. Buscar vehículo por placa");
		System.out.println("4. Editar vehículo");
		System.out.println("5. Eliminar vehículo");
		System.out.println("0. Salir");
	}

	// ---------- CREAR ----------
	private static void crearVehiculo() {
		try {
			System.out.println("\n--- Registrar nuevo vehículo ---");

			System.out.print("Placa: ");
			String placa = sc.nextLine();

			System.out.print("Marca: ");
			String marca = sc.nextLine();

			System.out.print("Modelo: ");
			String modelo = sc.nextLine();

			System.out.print("Capacidad de carga (kg): ");
			double capacidad = sc.nextDouble();
			sc.nextLine();

			System.out.println("\n--- Datos del conductor ---");
			System.out.print("ID del conductor (número): ");
			int idConductor = sc.nextInt();
			sc.nextLine();

			System.out.print("Nombre del conductor: ");
			String nombreConductor = sc.nextLine();

			System.out.print("Tipo de licencia: ");
			String licencia = sc.nextLine();

			Conductor conductor = new Conductor(idConductor, nombreConductor, licencia);

			System.out.println("\nTipo de vehículo:");
			System.out.println("1. Bus");
			System.out.println("2. Camión");
			System.out.print("Seleccione: ");
			int tipo = sc.nextInt();
			sc.nextLine();

			Vehiculo v;

			if (tipo == 1) {
				System.out.print("Número de pasajeros: ");
				int numPasajeros = sc.nextInt();
				sc.nextLine();
				v = new Bus(placa, marca, modelo, capacidad, numPasajeros, conductor);
			} else if (tipo == 2) {
				System.out.print("Tipo de mercancía: ");
				String tipoMercancia = sc.nextLine();
				v = new Camion(placa, marca, modelo, capacidad, tipoMercancia, conductor);
			} else {
				System.out.println("❌ Tipo de vehículo inválido. Cancelando registro.");
				return;
			}

			boolean creado = servicio.create(v);
			if (creado) {
				System.out.println("✅ Vehículo registrado correctamente.");
			} else {
				System.out.println("⚠️ No se pudo registrar el vehículo (puede que la placa ya exista).");
			}

		} catch (InputMismatchException e) {
			System.out.println("❌ Error: datos numéricos inválidos.");
			sc.nextLine();
		}
	}

	// ---------- BUSCAR ----------
	private static void buscarVehiculo() {
		System.out.println("\n--- Buscar vehículo ---");
		System.out.print("Ingresa la placa: ");
		String placa = sc.nextLine();

		Vehiculo v = servicio.read(placa);
		if (v != null) {
			System.out.println("✅ Vehículo encontrado:");
			System.out.println(v);
		} else {
			System.out.println("⚠️ No se encontró vehículo con esa placa.");
		}
	}

	// ---------- EDITAR ----------
	private static void editarVehiculo() {
		try {
			System.out.println("\n--- Editar vehículo ---");
			System.out.print("Placa del vehículo a editar: ");
			String placa = sc.nextLine();

			Vehiculo existente = servicio.read(placa);
			if (existente == null) {
				System.out.println("⚠️ No existe un vehículo con esa placa.");
				return;
			}

			System.out.println("\n✅ Vehículo actual:");
			System.out.println(existente);

			System.out.println("\n--- Ingrese los NUEVOS datos ---");

			System.out.print("Nueva placa (puede ser la misma): ");
			String nuevaPlaca = sc.nextLine();

			System.out.print("Nueva marca: ");
			String marca = sc.nextLine();

			System.out.print("Nuevo modelo: ");
			String modelo = sc.nextLine();

			System.out.print("Nueva capacidad de carga (kg): ");
			double capacidad = sc.nextDouble();
			sc.nextLine();

			System.out.println("\n--- Nuevos datos del conductor ---");
			System.out.print("Nuevo ID del conductor: ");
			int idConductor = sc.nextInt();
			sc.nextLine();

			System.out.print("Nuevo nombre del conductor: ");
			String nombreConductor = sc.nextLine();

			System.out.print("Nuevo tipo de licencia: ");
			String licencia = sc.nextLine();

			Conductor conductor = new Conductor(idConductor, nombreConductor, licencia);

			Vehiculo nuevoVehiculo;

			if (existente instanceof Bus) {
				System.out.print("Nuevo número de pasajeros: ");
				int numPasajeros = sc.nextInt();
				sc.nextLine();
				nuevoVehiculo = new Bus(nuevaPlaca, marca, modelo, capacidad, numPasajeros, conductor);
			} else if (existente instanceof Camion) {
				System.out.print("Nuevo tipo de mercancía: ");
				String tipoMercancia = sc.nextLine();
				nuevoVehiculo = new Camion(nuevaPlaca, marca, modelo, capacidad, tipoMercancia, conductor);
			} else {
				System.out.println("⚠️ Tipo de vehículo desconocido. No se puede editar.");
				return;
			}

			boolean editado = servicio.update(placa, nuevoVehiculo);
			if (editado) {
				System.out.println("✅ Vehículo editado correctamente.");
			} else {
				System.out.println("⚠️ No se pudo editar el vehículo.");
			}

		} catch (InputMismatchException e) {
			System.out.println("⚠️ Error en los datos numéricos.");
			sc.nextLine();
		}
	}

	// ---------- ELIMINAR ----------
	private static void eliminarVehiculo() {
		System.out.println("\n--- Eliminar vehículo ---");
		System.out.print("Placa del vehículo a eliminar: ");
		String placa = sc.nextLine();

		boolean eliminado = servicio.delete(placa);
		if (eliminado) {
			System.out.println("✅ Vehículo eliminado correctamente.");
		} else {
			System.out.println("⚠️ No se encontró vehículo con esa placa.");
		}
	}

	// ---------- LISTAR ----------
	private static void listarVehiculos() {
		System.out.println("\n--- Lista de vehículos registrados ---");
		servicio.listar();
	}
}
