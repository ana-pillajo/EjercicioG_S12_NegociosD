import java.util.ArrayList;

public class ProcesadorPagos {
    private ArrayList<MetodoPago> metodos;

    public ProcesadorPagos() {
        metodos = new ArrayList<>();
    }

    public void agregarMetodo(MetodoPago metodo) {
        if (metodo != null) {
            metodos.add(metodo);
        }
    }

    public double calcularComisionTotal(double monto) {
        double total = 0;
        for (MetodoPago metodo : metodos) {
            total += metodo.calcularComision(monto);
        }
        return total;
    }

    public String generarResumen(double monto) {
        StringBuilder sb = new StringBuilder();
        for (MetodoPago metodo : metodos) {
            double comision = metodo.calcularComision(monto);
            sb.append(metodo.mostrarInformacion())
                    .append(" | Monto: ").append(monto)
                    .append(" | Comision: ").append(comision)
                    .append("\n");
        }
        return sb.toString().trim();
    }
}