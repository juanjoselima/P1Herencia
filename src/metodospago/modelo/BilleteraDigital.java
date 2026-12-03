package metodospago.modelo;

public class BilleteraDigital extends MetodoPago{
    private double porcentajeComision;

    public BilleteraDigital(String titular, String referencia, double porcentajeComision) {
        super(titular, referencia);
        this.porcentajeComision = porcentajeComision;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    @Override
    public double calcularComision(double monto) {
        return monto * porcentajeComision / 100;
    }

    @Override
    public String mostrarInformacion(){
        return "Billetera digital\n" + super.mostrarInformacion() + "\nPorcentaje de comision: " + porcentajeComision + "%";
    }
}
