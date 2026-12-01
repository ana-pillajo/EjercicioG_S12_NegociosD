public class Main {
    public static void main(String[] args) {
        ProcesadorPagos procesador = new ProcesadorPagos();

        MetodoPago m1 = new TarjetaCredito("Ana", "TC-01", 3.0);
        MetodoPago m2 = new TransferenciaBancaria("Luis", "TR-10", 1.50);
        MetodoPago m3 = new BilleteraDigital("Mia", "BD-05", 1.2);

        procesador.agregarMetodo(m1);
        procesador.agregarMetodo(m2);
        procesador.agregarMetodo(m3);

        System.out.println(procesador.generarResumen(100));
        System.out.println("Comision total: " + procesador.calcularComisionTotal(100));
    }
}