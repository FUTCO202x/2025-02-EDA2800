package domain;

public class Corriente extends Cuenta{
    private double impuesto;

    public Corriente(String numeroCuenta, long dniCliente, double saldoActual, double impuesto) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.impuesto = impuesto;
    }

    public Corriente() {
        super(null, 0, 0);
    }

    public double getImpuesto() {
        return impuesto;
    }

    @Override
    public String toString() {
        return super.toString();
    }

}
