package banco;


public class CuentaInversion extends CuentaBancaria {
    //Atributos propios
    private double tasaAnual;
    private int plazoMeses;
    private double penalizacionRetiroAnticipado;

    public CuentaInversion(String numeroCuenta,
                           String titular,
                           double saldo,
                           double tasaAnual,
                           int plazoMeses,
                           double penalizacionRetiroAnticipado) {
        //Atributos heredados
        super(numeroCuenta, titular, saldo);

        this.tasaAnual = tasaAnual;
        this.plazoMeses = plazoMeses;
        this.penalizacionRetiroAnticipado =
                penalizacionRetiroAnticipado;
    }

    @Override
    //Metodo heredado
    public String describir() {
        return super.describir()
                + " - Plazo: "
                + plazoMeses
                + " meses"
                + " - Tasa anual: "
                + tasaAnual
                + "%";
    }

    @Override
    //Metodo heredado
    public double calcularComision() {
        return penalizacionRetiroAnticipado;
    }

    @Override
    //Metodo heredado
    public void realizarRetiro(double monto) {

        double nuevoSaldo =
                getSaldo()
                        - monto
                        - penalizacionRetiroAnticipado;

        setSaldo(nuevoSaldo);
    }

    public double calcularComision(int mesesTranscurridos) {

        if (mesesTranscurridos >= plazoMeses) {
            return 0.0;
        }

        return penalizacionRetiroAnticipado;
    }
}