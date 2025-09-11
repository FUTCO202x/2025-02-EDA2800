package domain;

public class Corriente extends Cuenta {

    @Override
    public String toString() {
        return "Corriente [impuesto=" + impuesto + ", getNumeroCuenta()=" + getNumeroCuenta() + ", getDniCliente()="
                + getDniCliente() + ", getSaldoActual()=" + getSaldoActual() + ", getClass()=" + getClass()
                + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }

    private double impuesto;

    public Corriente(String numeroCuenta, long dniCliente, double saldoActual, double impuesto) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.impuesto = impuesto;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }

}



