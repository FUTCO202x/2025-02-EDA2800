package domain;

public class Ahorro extends Cuenta {

    @Override
    public String toString() {
        return "Ahorro [fechaCreacion=" + fechaCreacion + ", getNumeroCuenta()=" + getNumeroCuenta()
                + ", getDniCliente()=" + getDniCliente() + ", getSaldoActual()=" + getSaldoActual() + ", getClass()="
                + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }

    private String fechaCreacion;

    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual, String fechaCreacion) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

}


