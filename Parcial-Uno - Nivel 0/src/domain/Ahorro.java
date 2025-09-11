package domain;

public class Ahorro extends Cuenta{
    private String fechaCreacion;


    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual, String fechaCreacion) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.fechaCreacion = fechaCreacion;
    }

    public Ahorro() {
        super(null, 0, 0);
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    @Override
    public String toString() {
        return super.toString();
    }

}
