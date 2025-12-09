package oop.adapter;

import java.util.ArrayList;
import java.util.List;

public class ProcesadorPagos {
    private List<MetodoPago> metodosPago;

    public ProcesadorPagos() {
        metodosPago = new ArrayList<>();
    }

    public void agregarMetodoPago(MetodoPago metodo) {
        metodosPago.add(metodo);
        System.out.println(" Método de pago agregado: " + metodo.obtenerTipo());
    }

    public void procesarPago(int indiceMetodo, double monto) {
        if (indiceMetodo >= 0 && indiceMetodo < metodosPago.size()) {
            MetodoPago metodo = metodosPago.get(indiceMetodo);
            System.out.println("\n=== INICIANDO PAGO ===");
            System.out.println(" Método: " + metodo.obtenerTipo());
            metodo.pagar(monto);
            System.out.println("=== PAGO COMPLETADO ===\n");
        } else {
            System.out.println("Error: Método de pago no válido ");
        }
    }

    public void mostrarMetodosDisponibles() {
        System.out.println("\n=== MÉTODOS DE PAGO DISPONIBLES ===");
        for (int i = 0; i < metodosPago.size(); i++) {
            System.out.println(i + ". " + metodosPago.get(i).obtenerTipo());
        }
    }
}
