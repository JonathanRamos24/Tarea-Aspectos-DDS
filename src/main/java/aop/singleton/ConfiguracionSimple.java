package aop.singleton;

public class ConfiguracionSimple {
    private String apiKey;
    private String modo;

    public ConfiguracionSimple() {
        // Constructor público - la restricción Singleton se aplica por AOP
        this.apiKey = "default_key";
        this.modo = "produccion";
        System.out.println("ConfiguracionSimple creada");
    }

    public String getApiKey() { return apiKey; }
    public void setApiKey(String apiKey) { this.apiKey = apiKey; }
    public String getModo() { return modo; }
    public void setModo(String modo) { this.modo = modo; }

    public void mostrarInfo() {
        System.out.println("API Key: " + apiKey);
        System.out.println("Modo: " + modo);
    }
}
