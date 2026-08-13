package banco;

public class CuentaAhorros extends CuentaBancaria {
    //Atributos propios
    private double tasaInteresMensual;
    private double saldoMinimo;
    //Constructor
    public CuentaAhorros(String numeroCuenta,
                         String titular,
                         double saldo,
                         double tasaInteresMensual,
                         double saldoMinimo) {
        //atributos heredados del padre
        super(numeroCuenta, titular, saldo);

        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }
    //Anotación para que la hija pueda modificar el metodo heredado
    @Override
    //Metodo heredado
    public String describir() {
        return super.describir()
                + " - Tasa mensual: "
                + tasaInteresMensual
                + "%";
    }

    @Override
    //Metodo heredado
    public double calcularComision() {
        if (getSaldo() >= saldoMinimo) {
            return 0.0;
        }

        return 12000.0;
    }
    //Metodo para realizar retiro
    public void realizarRetiro(double monto, boolean esUrgente) {

        if (!esUrgente) {
            super.realizarRetiro(monto);
            return;
        }

        double saldoResultante = getSaldo() - monto;

        if (monto > 0 && saldoResultante >= 0) {

            if (saldoResultante < saldoMinimo) {
                setSaldo(saldoResultante);
            }
        }
    }
    //Metodo para calcular interes cada mes
    public double calcularInteresDelMes() {
        return getSaldo() * tasaInteresMensual / 100;
    }
}
