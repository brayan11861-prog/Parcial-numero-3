package co.edu.poli.modelo;

import java.io.*;

public class SerializacionUtil {

	public static void guardar(Object obj, String archivo) {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
			oos.writeObject(obj);
			System.out.println("Datos serializados correctamente en '" + archivo + "'");
		} catch (IOException e) {
			System.out.println("Error al guardar: " + e.getMessage());
		}
	}

	public static Object leer(String archivo) {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
			Object obj = ois.readObject();
			System.out.println("Datos cargados desde '" + archivo + "'");
			return obj;
		} catch (IOException | ClassNotFoundException e) {
			System.out.println("No se pudo leer el archivo: " + e.getMessage());
			return null;
		}
	}
}
