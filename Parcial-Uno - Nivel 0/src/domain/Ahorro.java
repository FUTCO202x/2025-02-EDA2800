package domain;

public class Ahorro extends Cuenta{
    private String fechaCreacion;

    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.fechaCreacion = java.time.LocalDate.now().toString(); // asigna fecha actual
    }

    @Override
    public String toString() {
        return "Ahorro{" +
                "numeroCuenta='" + getNumeroCuenta() + '\'' +
                ", dniCliente=" + getDniCliente() +
                ", saldoActual=" + getSaldoActual() +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                '}';
    }
}




