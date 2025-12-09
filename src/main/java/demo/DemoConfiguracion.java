package demo;

import oop.singleton.ConfiguracionGlobal;

public class DemoConfiguracion {
    public static void main(String[] args) {
        // Obtener la instancia única
        ConfiguracionGlobal config1 = ConfiguracionGlobal.getInstancia();
        config1.mostrarConfiguracion();

        // Intentar crear otra instancia
        ConfiguracionGlobal config2 = ConfiguracionGlobal.getInstancia();

        // Verificar que sea la misma instancia
        System.out.println("\n=== VERIFICACION SINGLETON ===");
        System.out.println(" Son la misma instancia? " + (config1 == config2));
        System.out.println("Hash config1: " + System.identityHashCode(config1));
        System.out.println("Hash config2: " + System.identityHashCode(config2));

        // Modificar configuración
        config1.setModoEjecucion("desarrollo");
        config1.setMaxIntentosPago(5);

        // Verificar que los cambios se reflejan en ambas referencias
        System.out.println("\n=== CAMBIOS EN CONFIGURACION ===");
        System.out.println("Modo desde config1: " + config1.getModoEjecucion());
        System.out.println("Modo desde config2: " + config2.getModoEjecucion());
        System.out.println("Intentos desde config1: " + config1.getMaxIntentosPago());
        System.out.println("Intentos desde config2: " + config2.getMaxIntentosPago());
    }
}
