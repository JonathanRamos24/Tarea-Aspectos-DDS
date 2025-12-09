package aop.adapter;

import oop.adapter.MetodoPago;

public class ProcesadorPagosAOP implements MetodoPago {
    private String tipo;

    public ProcesadorPagosAOP(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public void pagar(double monto) {
        // Este método será interceptado por el aspecto
        System.out.println("Procesando pago genérico de $" + monto);
    }

    @Override
    public String obtenerTipo() {
        return tipo;
    }
}
