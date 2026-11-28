package banco.mexicano;

public class Cuenta {

    private double saldo;
    private String titular;

    public Cuenta() {
        this.saldo = 0.0;
        this.titular = "Cliente Banco Mexicano";
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getSaldoFormateado() {
        return String.format("$ %.2f", saldo);
    }

    public boolean depositar(double cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        saldo = saldo + cantidad;
        return true;
    }

    public boolean retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            return false;
        }
        saldo = saldo - cantidad;
        return true;
    }
}
