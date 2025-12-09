package oop.adapter;

public class AdaptadorPayPal implements MetodoPago {
    private PayPalAPI paypal;
    private String descripcion;

    public AdaptadorPayPal(String email, String token, String descripcion) {
        this.paypal = new PayPalAPI(email, token);
        this.descripcion = descripcion;
    }

    @Override
    public void pagar(double monto) {
        paypal.realizarPagoPayPal(monto, descripcion);
    }

    @Override
    public String obtenerTipo() {
        return "PayPal (" + paypal.obtenerEmail() + ")";
    }
}
