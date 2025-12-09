package oop.adapter;

public class BitcoinAPI {
    private String direccionBilletera;

    public BitcoinAPI(String direccionBilletera) {
        this.direccionBilletera = direccionBilletera;
    }

    public void enviarBitcoin(double montoUSD, String direccionDestino) {
        double montoBTC = montoUSD / 45000.0; // conversión ficticia
        System.out.println("=== Transacción Bitcoin ===");
        System.out.println(" Billetera origen: " + direccionBilletera);
        System.out.println(" Billetera destino: " + direccionDestino);
        System.out.println(" Monto: " + montoBTC + " BTC ($" + montoUSD + ")");
        System.out.println(" Estado: Confirmando en blockchain ...");
        System.out.println(" Hash transacción: 0x" + Integer.toHexString(direccionDestino.hashCode()));
    }

    public String obtenerDireccion() {
        return direccionBilletera;
    }
}
