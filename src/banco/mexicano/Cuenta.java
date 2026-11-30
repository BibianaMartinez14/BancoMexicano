package banco.mexicano;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Cuenta {

    private double saldo;
    private String titular;

    public Cuenta() {
        this.saldo = 0.0;
        this.titular = "Cliente Banco Mexicano";
        cargarSaldo();
    }
public void cargarSaldo() {
    try {
        Connection con = ConexionDB.conectar();
        PreparedStatement ps = con.prepareStatement("SELECT Titular, Saldo FROM cuentas WHERE ID = 1");
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            this.titular = rs.getString("Titular");
            this.saldo = rs.getDouble("Saldo");
        }
        rs.close();
        ps.close();
        con.close();
    } catch (SQLException e) {
        System.out.println("Error al cargar saldo: " + e.getMessage());
    }
}

private void guardarSaldo() {
    try {
        Connection con = ConexionDB.conectar();
        PreparedStatement ps = con.prepareStatement("UPDATE cuentas SET Saldo = ? WHERE ID = 1");
        ps.setDouble(1, this.saldo);
        ps.executeUpdate();
        ps.close();
        con.close();
    } catch (SQLException e) {
        System.out.println("Error al guardar saldo: " + e.getMessage());
    }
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
        guardarSaldo();
        return true;
    }

    public boolean retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            return false;
        }
        saldo = saldo - cantidad;
        guardarSaldo();
        return true;
    }
}
