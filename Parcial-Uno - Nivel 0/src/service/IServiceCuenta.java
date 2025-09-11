
package service;

import java.util.List;
import domain.Cuenta;

public interface IServiceCuenta {
    List<Cuenta> obtenerCuentas();
    void agregarCuenta(Cuenta cuenta);
    Cuenta buscarPorNumeroCuenta(String numeroCuenta);
}

