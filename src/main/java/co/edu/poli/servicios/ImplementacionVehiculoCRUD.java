package co.edu.poli.servicios;

import co.edu.poli.modelo.RepositorioVehiculo;
import co.edu.poli.modelo.Vehiculo;

public class ImplementacionVehiculoCRUD implements OperacionVehiculoCRUD {

    @Override
    public boolean create(Vehiculo v) {
        if (RepositorioVehiculo.buscarPorPlaca(v.getPlaca()) != null) {
            System.out.println("⚠️ Ya existe un vehículo con la placa " + v.getPlaca());
            return false;
        }
        RepositorioVehiculo.agregarVehiculo(v);
        return true;
    }

    @Override
    public Vehiculo read(String placa) {
        return RepositorioVehiculo.buscarPorPlaca(placa);
    }

    @Override
    public boolean update(String placa, Vehiculo nuevoVehiculo) {
        return RepositorioVehiculo.modificarVehiculo(placa, nuevoVehiculo);
    }

    @Override
    public boolean delete(String placa) {
        return RepositorioVehiculo.eliminarVehiculo(placa);
    }

    @Override
    public void listar() {
        RepositorioVehiculo.listarVehiculos();
    }
}
