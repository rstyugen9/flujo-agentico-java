package mx.empresa.flujo.patrones.abstractfactory;

/**
 * Fábrica concreta 2: familia "formal".
 * Demuestra la utilidad del patrón: los casos de uso funcionan igual con esta
 * familia, que usa un tono de correo formal y un comprobante enmarcado.
 */
public class FabricaServiciosFormal implements FabricaServicios {

    @Override
    public Notificador crearNotificador() {
        return (destino, mensaje) ->
                System.out.println("[CORREO a " + destino + "] Estimado/a: " + mensaje + " Saludos cordiales.");
    }

    @Override
    public GeneradorComprobante crearGeneradorComprobante() {
        return (titulo, detalle) -> "+--------------------------------+\n"
                + "  COMPROBANTE OFICIAL: " + titulo + "\n"
                + "+--------------------------------+\n" + detalle;
    }
}
