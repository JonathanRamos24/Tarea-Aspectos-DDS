package oop.adapter;

public class TarjetaCredito implements MetodoPago {
    private String numeroTarjeta;
    private String nombreTitular;

    public TarjetaCredito(String numeroTarjeta, String nombreTitular) {
        this.numeroTarjeta = numeroTarjeta;
        this.nombreTitular = nombreTitular;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Procesando pago con tarjeta de crédito:");
        System.out.println(" Titular: " + nombreTitular);
        System.out.println(" Tarjeta: " + (numeroTarjeta.length() > 4 ? numeroTarjeta.substring(numeroTarjeta.length()-4) : numeroTarjeta));
        System.out.println(" Monto: $" + monto);
        System.out.println(" Estado: Pago aprobado");
    }

    @Override
    public String obtenerTipo() {
        return "Tarjeta de Crédito";
    }
}
