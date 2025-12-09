package aop.adapter;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import oop.adapter.MetodoPago;
import oop.adapter.PayPalAPI;
import oop.adapter.BitcoinAPI;

@Aspect
public class AdaptadorPagosAspect {

    @Pointcut("execution(* oop.adapter.MetodoPago.pagar(double)) && args(monto)")
    public void puntoCortePagar(double monto) {}

    @Pointcut("execution(* oop.adapter.PayPalAPI.realizarPagoPayPal(double, String))")
    public void puntoCortePayPal() {}

    @Pointcut("execution(* oop.adapter.BitcoinAPI.enviarBitcoin(double, String))")
    public void puntoCorteBitcoin() {}

    @Before("puntoCortePagar(monto) && target(metodo)")
    public void adaptarPagoDinamico(JoinPoint joinPoint, double monto, MetodoPago metodo) {
        System.out.println("\n[AOP] Interceptando pago ...");
        System.out.println("[AOP] Tipo: " + metodo.obtenerTipo());
        System.out.println("[AOP] Monto: $" + monto);
        registrarAuditoria(metodo.obtenerTipo(), monto);
        if (monto < 0.01) {
            throw new IllegalArgumentException("[AOP] Error: Monto mínimo no alcanzado");
        }
        if (metodo.obtenerTipo().contains("Bitcoin")) {
            double montoBTC = convertirUSDABTC(monto);
            System.out.println("[AOP] Conversión: $" + monto + " = " + montoBTC + " BTC");
        }
    }

    @Before("puntoCortePayPal() && args(monto, descripcion)")
    public void procesarPayPal(JoinPoint joinPoint, double monto, String descripcion) {
        System.out.println("[AOP PayPal] Enrutando a gateway PayPal");
        System.out.println("[AOP PayPal] Descripción: " + descripcion);
        Object target = joinPoint.getTarget();
        if (target instanceof PayPalAPI) {
            PayPalAPI paypal = (PayPalAPI) target;
            if (!paypal.obtenerEmail().contains("@")) {
                throw new IllegalArgumentException("[AOP PayPal] Email inválido");
            }
        }
    }

    @Before("puntoCorteBitcoin() && args(montoUSD, direccionDestino)")
    public void procesarBitcoin(JoinPoint joinPoint, double montoUSD, String direccionDestino) {
        System.out.println("[AOP Bitcoin] Enrutando a red Bitcoin");
        System.out.println("[AOP Bitcoin] Dirección destino: " + direccionDestino);
        if (!direccionDestino.startsWith("1") && !direccionDestino.startsWith("3") && !direccionDestino.startsWith("bc1")) {
            System.out.println("[AOP Bitcoin] Advertencia: Formato de dirección no estándar");
        }
    }

    private void registrarAuditoria(String tipoPago, double monto) {
        System.out.println("[AOP Auditoria] Registrando: " + tipoPago + " - $" + monto);
    }

    private double convertirUSDABTC(double usd) {
        return usd / 45000.0;
    }
}
