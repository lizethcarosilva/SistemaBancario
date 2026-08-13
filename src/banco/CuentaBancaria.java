package banco;

public class CuentaBancaria {
    //Variables
    private String numeroCuenta;
    private String titular;
    private double saldo;
    //Constructor
    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }
    //Get para obtener número de cuenta
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    //Get para obtener titular de la cuenta
    public String getTitular() {
        return titular;
    }
    //Get para obtener el saldo de la cuenta
    public double getSaldo() {
        return saldo;
    }
    //Set para modificar el saldo de la cuenta es de tipo protected para que sus hijas puedan modificar
    protected void setSaldo(double nuevoSaldo) {
        saldo = nuevoSaldo;
    }
    //Metodo tipo String para generar la descripción de la cuenta teniendo en cuenta sus atributos
    public String describir() {
        return "Cuenta: " + numeroCuenta
                + " - Titular: " + titular
                + " - Saldo: $" + saldo;
    }
    //Metodo de calcular comision que la hija podra ajustar
    public double calcularComision() {
        return 0.0;
    }
    //Metodo para realizar retiro
    public void realizarRetiro(double monto) {
        if (monto > 0 && monto <= saldo) {
            setSaldo(saldo - monto);
        }
    }
}
