package service;
import java.util.ArrayList;
import java.util.List;
import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;

public class ServiceCuenta implements IServiceCuenta {

    private final List<Cuenta> cuentas = new ArrayList<>();

    public ServiceCuenta() {
      
        cuentas.add(new Corriente("1002", 124, 2000.00,0.3));
        cuentas.add(new Corriente("1003", 125, 500.00,0.5));
        cuentas.add(new Corriente("1004", 126, 750.00,0.7));
        cuentas.add(new Corriente("1010", 132, 600.00,0.4));
        cuentas.add(new Corriente("1011", 133, 2200.00,0.5));
        cuentas.add(new Corriente("1012", 134, 3300.00,0.5));
        cuentas.add(new Corriente("1013", 135, 1100.00,0.5));
        cuentas.add(new Corriente("1014", 136, 2700.00,0.3));
        cuentas.add(new Corriente("1016", 138, 1600.00,03));
        cuentas.add(new Corriente("1017", 139, 2500.00,0.3));
        cuentas.add(new Corriente("1020", 142, 2900.00,0.3));
    }

@Override
    public List<Cuenta> obtenerCuentas() {
        return cuentas;
    }

    @Override
    public Cuenta obtenernumeroCuenta(String numeroCuenta) {
        return null;
    }

    @Override
    public void crearCuenta(Cuenta cuenta) {

    }

    @Override
    public void retirarDinero(String numeroCuenta, double retiro) {

    }

    @Override
    public void ingresarDinero(String numeroCuenta, double ingreso) {

    }

}

    
