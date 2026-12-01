package mx.empresa.flujo.patrones.abstractfactory;

/**
 * PATRÓN ABSTRACT FACTORY: fábrica abstracta.
 * Crea una FAMILIA de productos relacionados (notificador + comprobante) sin que
 * el cliente conozca las clases concretas. Cambiar de familia = cambiar de fábrica.
 */
public interface FabricaServicios {

    /** Crea el notificador de esta familia. */
    Notificador crearNotificador();

    /** Crea el generador de comprobantes de esta familia. */
    GeneradorComprobante crearGeneradorComprobante();
}
