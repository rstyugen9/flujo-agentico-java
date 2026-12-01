package mx.empresa.flujo.patrones.abstractfactory;

/**
 * Fábrica concreta 1: familia "consola".
 * Avisos cortos impresos en pantalla y comprobantes con encabezado sencillo.
 */
public class FabricaServiciosConsola implements FabricaServicios {

    @Override
    public Notificador crearNotificador() {
        return (destino, mensaje) -> System.out.println("[AVISO para " + destino + "] " + mensaje);
    }

    @Override
    public GeneradorComprobante crearGeneradorComprobante() {
        return (titulo, detalle) -> "=== " + titulo + " ===\n" + detalle;
    }
}
