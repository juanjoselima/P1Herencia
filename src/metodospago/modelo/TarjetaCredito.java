package metodospago.modelo;

public class TarjetaCredito extends MetodoPago{
    private double porcentajeComision;

    public TarjetaCredito(String titular, String referencia, double porcentajeComision) {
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
        return "Tarjeta de credito\n" + super.mostrarInformacion() + "\nPorcentaje de comision: " + porcentajeComision + "%";
    }
}
