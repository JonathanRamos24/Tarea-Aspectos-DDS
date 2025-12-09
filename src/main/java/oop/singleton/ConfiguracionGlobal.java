package oop.singleton;

public class ConfiguracionGlobal {
    private static ConfiguracionGlobal instancia;

    // Parámetros de configuración
    private String apiKeyPayPal;
    private String apiKeyStripe;
    private String urlServicioPagos;
    private String modoEjecucion;
    private int maxIntentosPago;
    private boolean logsHabilitados;

    private ConfiguracionGlobal() {
        cargarConfiguracionPorDefecto();
        System.out.println(" Configuración global inicializada");
    }

    public static ConfiguracionGlobal getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionGlobal();
        }
        return instancia;
    }

    private void cargarConfiguracionPorDefecto() {
        this.apiKeyPayPal = "pk_test_123456789";
        this.apiKeyStripe = "sk_test_987654321";
        this.urlServicioPagos = "https://api.pagos.com/v1";
        this.modoEjecucion = "produccion";
        this.maxIntentosPago = 3;
        this.logsHabilitados = true;
    }

    // Getters y setters
    public String getApiKeyPayPal() { return apiKeyPayPal; }
    public void setApiKeyPayPal(String apiKeyPayPal) { this.apiKeyPayPal = apiKeyPayPal; }
    public String getApiKeyStripe() { return apiKeyStripe; }
    public void setApiKeyStripe(String apiKeyStripe) { this.apiKeyStripe = apiKeyStripe; }
    public String getUrlServicioPagos() { return urlServicioPagos; }
    public void setUrlServicioPagos(String urlServicioPagos) { this.urlServicioPagos = urlServicioPagos; }
    public String getModoEjecucion() { return modoEjecucion; }
    public void setModoEjecucion(String modoEjecucion) { this.modoEjecucion = modoEjecucion; }
    public int getMaxIntentosPago() { return maxIntentosPago; }
    public void setMaxIntentosPago(int maxIntentosPago) { this.maxIntentosPago = maxIntentosPago; }
    public boolean isLogsHabilitados() { return logsHabilitados; }
    public void setLogsHabilitados(boolean logsHabilitados) { this.logsHabilitados = logsHabilitados; }

    public void mostrarConfiguracion() {
        System.out.println("\n=== CONFIGURACION GLOBAL ===");
        System.out.println("URL Servicio Pagos: " + urlServicioPagos);
        System.out.println("Modo Ejecución: " + modoEjecucion);
        System.out.println(" Máx Intentos Pago: " + maxIntentosPago);
        System.out.println("Logs Habilitados: " + logsHabilitados);
        System.out.println("API Key PayPal: " + (apiKeyPayPal.length()>8 ? apiKeyPayPal.substring(0,8) + "..." : apiKeyPayPal));
        System.out.println("API Key Stripe: " + (apiKeyStripe.length()>8 ? apiKeyStripe.substring(0,8) + "..." : apiKeyStripe));
    }
}
