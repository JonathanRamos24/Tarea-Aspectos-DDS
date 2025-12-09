package oop.adapter;

public class PayPalAPI {
    private String email;
    private String tokenAcceso;

    public PayPalAPI(String email, String tokenAcceso) {
        this.email = email;
        this.tokenAcceso = tokenAcceso;
    }

    public void realizarPagoPayPal(double cantidad, String descripcion) {
        System.out.println("=== Procesando pago con PayPal ===");
        System.out.println(" Email: " + email);
        System.out.println(" Monto: $" + cantidad);
        System.out.println(" Descripción: " + descripcion);
        System.out.println(" Token: " + (tokenAcceso.length()>8 ? tokenAcceso.substring(0,8) + "..." : tokenAcceso));
        System.out.println(" Estado: Transacción completada");
    }

    public String obtenerEmail() {
        return email;
    }
}
