package oop.adapter;

public class AdaptadorBitcoin implements MetodoPago {
    private BitcoinAPI bitcoin;
    private String direccionDestino;

    public AdaptadorBitcoin(String direccionBilletera, String direccionDestino) {
        this.bitcoin = new BitcoinAPI(direccionBilletera);
        this.direccionDestino = direccionDestino;
    }

    @Override
    public void pagar(double monto) {
        bitcoin.enviarBitcoin(monto, direccionDestino);
    }

    @Override
    public String obtenerTipo() {
        String d = bitcoin.obtenerDireccion();
        return "Bitcoin (" + (d.length()>8 ? d.substring(0,8) + "..." : d) + ")";
    }
}
