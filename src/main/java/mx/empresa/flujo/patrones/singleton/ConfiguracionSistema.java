package mx.empresa.flujo.patrones.singleton;

/**
 * PATRÓN SINGLETON.
 * Garantiza que exista una única configuración de empresa en toda la aplicación.
 * Se usa la inicialización temprana (eager): la instancia se crea al cargar la clase,
 * lo que además la hace segura en entornos con varios hilos.
 */
public final class ConfiguracionSistema {

    /** Única instancia, creada una sola vez al cargar la clase. */
    private static final ConfiguracionSistema INSTANCIA = new ConfiguracionSistema();

    private final String empresa = "Abarrotes La Esquina";
    private final String moneda = "MXN";

    /** Constructor privado: impide crear instancias desde fuera con {@code new}. */
    private ConfiguracionSistema() { }

    /** Punto de acceso global a la instancia única. */
    public static ConfiguracionSistema obtenerInstancia() {
        return INSTANCIA;
    }

    public String getEmpresa() { return empresa; }
    public String getMoneda() { return moneda; }
}
