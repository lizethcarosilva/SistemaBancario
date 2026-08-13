package banco;

public class CuentaCorriente extends CuentaBancaria {
    //Atributos propios
    private double comisionPorTransaccion;
    private double limiteSobregiro;

    public CuentaCorriente(String numeroCuenta,
                           String titular,
                           double saldo,
                           double comisionPorTransaccion,
                           double limiteSobregiro) {
        //Atributos heredados
        super(numeroCuenta, titular, saldo);

        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSobregiro = limiteSobregiro;
    }

    @Override
    //Metodo heredado
    public String describir() {
        return super.describir()
                + " - Comisión por transacción: $"
                + comisionPorTransaccion;
    }

    @Override
    //Metodo heredado
    public double calcularComision() {
        return comisionPorTransaccion;
    }

    @Override
    //Metodo heredado
    public void realizarRetiro(double monto) {

        double saldoResultante =
                getSaldo() - monto - comisionPorTransaccion;

        if (saldoResultante < -limiteSobregiro) {

            System.out.println(
                    "El retiro no es posible: supera el límite de sobregiro."
            );

            return;
        }

        setSaldo(saldoResultante);
    }
}