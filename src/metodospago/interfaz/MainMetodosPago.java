package metodospago.interfaz;

import metodospago.modelo.BilleteraDigital;
import metodospago.modelo.MetodoPago;
import metodospago.modelo.ProcesadorPagos;
import metodospago.modelo.TarjetaCredito;
import metodospago.modelo.TransferenciaBancaria;

public class MainMetodosPago {
    static void main() {
        ProcesadorPagos procesador = new ProcesadorPagos();
        //no se puede crear objetos de una clase abstracta
        // MetodoPago m = new MetodoPago("Pedro", "X-01");

        MetodoPago m1 = new TarjetaCredito("Ana", "TC-01", 3.0);
        MetodoPago m2 = new TransferenciaBancaria("Luis", "TR-10", 1.50);
        MetodoPago m3 = new BilleteraDigital("Mia", "BD-05", 1.2);

        procesador.agregarMetodo(m1);
        procesador.agregarMetodo(m2);
        procesador.agregarMetodo(m3);

        System.out.println(procesador.generarResumen(100));
        System.out.println("Comision total: " + procesador.calcularComisionTotal(100));

        MetodoPago menor = procesador.obtenerMetodoMenorComision(100);
        System.out.println();
        System.out.println("Metodo con menor comision:");
        System.out.println(menor.mostrarInformacion());
        System.out.println("Comision: " + menor.calcularComision(100));
    }
}
