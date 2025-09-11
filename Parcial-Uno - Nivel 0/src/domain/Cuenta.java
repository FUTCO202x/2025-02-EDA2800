package domain;

public abstract class Cuenta {
    private String numeroCuenta;
    private long dni;
    private double saldo;

    public Cuenta(String numeroCuenta, long dni, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.dni = dni;
        this.saldo = saldo;
    }

    // Getters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public long getDni() {
        return dni;
    }

    public double getSaldo() {
        return saldo;
    }

    // Setters si los necesitas (opcional)
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Puedes agregar un toString básico también si quieres
    @Override
    public String toString() {
        return "Cuenta{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", dni=" + dni +
                ", saldo=" + saldo +
                '}';
    }
}
