package aop.singleton;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.annotation.DeclareError;
import oop.singleton.ConfiguracionGlobal;

@Aspect
public class SingletonConfiguracionAspect {
    private static ConfiguracionGlobal instanciaUnica;
    private static int contadorInstancias = 0;

    @Pointcut("call(oop.singleton.ConfiguracionGlobal.new())")
    public void creacionConfiguracion() {}

    @DeclareError("call(oop.singleton.ConfiguracionGlobal.new()) && !within(aop.singleton.SingletonConfiguracionAspect)")
    public static final String errorSingleton =
            "ERROR: No se puede instanciar ConfiguracionGlobal directamente. Use SingletonConfiguracionAspect.getInstanciaUnica()";

    @Before("creacionConfiguracion()")
    public void controlarCreacionSingleton(JoinPoint joinPoint) {
        contadorInstancias++;
        System.out.println("[AOP Singleton] Intento de creación #" + contadorInstancias);
        if (contadorInstancias > 1) {
            System.out.println("[AOP Singleton] Ya existe una instancia! Bloqueando creación.");
            throw new IllegalStateException(" Violación de Singleton: Solo puede existir una instancia de ConfiguracionGlobal");
        } else {
            System.out.println("[AOP Singleton] Primera instancia creada exitosamente");
        }
    }

    @Pointcut("execution(* oop.singleton.ConfiguracionGlobal.*(..)) && !execution(* oop.singleton.ConfiguracionGlobal.new())")
    public void metodosConfiguracion() {}

    @Before("metodosConfiguracion()")
    public void asegurarInstanciaUnica(JoinPoint joinPoint) {
        if (instanciaUnica == null) {
            System.out.println("[AOP Singleton] Instancia no inicializada. Creando ...");
            instanciaUnica = new ConfiguracionGlobal();
        }
    }

    public static ConfiguracionGlobal getInstanciaUnica() {
        if (instanciaUnica == null) {
            synchronized (SingletonConfiguracionAspect.class) {
                if (instanciaUnica == null) {
                    System.out.println("[AOP Singleton] Creando instancia única ...");
                    instanciaUnica = new ConfiguracionGlobal();
                }
            }
        }
        return instanciaUnica;
    }

    @Pointcut("execution(* aop.singleton.SingletonConfiguracionAspect.getInstanciaUnica(..))")
    public void obtencionInstancia() {}

    @Before("obtencionInstancia()")
    public void registrarAcceso(JoinPoint joinPoint) {
        System.out.println("[AOP Singleton] Solicitud de instancia desde: " + joinPoint.getSourceLocation());
    }

    @Pointcut("execution(* oop.singleton.ConfiguracionGlobal.get*(..)) || execution(* oop.singleton.ConfiguracionGlobal.set*(..))")
    public void accesoPropiedades() {}

    @Before("accesoPropiedades()")
    public void logAccesoPropiedad(JoinPoint joinPoint) {
        String metodo = joinPoint.getSignature().getName();
        System.out.println("[AOP Singleton] Acceso a propiedad: " + metodo);
    }
}
