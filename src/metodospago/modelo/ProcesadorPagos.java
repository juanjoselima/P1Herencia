package metodospago.modelo;

import java.util.ArrayList;

public class ProcesadorPagos {
    private ArrayList<MetodoPago> metodos;

    public ProcesadorPagos() {
        metodos = new ArrayList<MetodoPago>();
    }

    public void agregarMetodo(MetodoPago metodo) {
        metodos.add(metodo);
    }

    public double calcularComisionTotal(double monto) {
        double total = 0;
        for (MetodoPago metodo : metodos) {
            // No preguntar si es Tarjeta, Transferencia o Billetera.
            // Invocar el mismo metodo polimorfico.
            total = total + metodo.calcularComision(monto);
        }
        return total;
    }

    public String generarResumen(double monto) {
        String resumen = "";
        for (MetodoPago metodo : metodos) {
            resumen = resumen + metodo.mostrarInformacion() + "\nComision: " + metodo.calcularComision(monto) + "\n\n";
        }
        return resumen;
    }

    public MetodoPago obtenerMetodoMenorComision(double monto) {
        MetodoPago menor = null;
        for (MetodoPago metodo : metodos) {
            if (menor == null || metodo.calcularComision(monto) < menor.calcularComision(monto)) {
                menor = metodo;
            }
        }
        return menor;
    }
}
