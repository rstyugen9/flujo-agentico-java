package mx.empresa.flujo.casosuso;

import mx.empresa.flujo.modelo.MovimientoInventario;
import mx.empresa.flujo.modelo.Producto;
import mx.empresa.flujo.patrones.abstractfactory.FabricaServicios;
import mx.empresa.flujo.patrones.factorymethod.FabricaEntrada;
import mx.empresa.flujo.patrones.singleton.ConfiguracionSistema;

/**
 * CASO DE USO 1: registrar la recepción de mercancía.
 * Patrones aplicados: Factory Method + Abstract Factory + Singleton.
 */
public class RegistrarEntradaInventario {

    private final FabricaServicios servicios; // Familia de servicios inyectada (Abstract Factory)

    public RegistrarEntradaInventario(FabricaServicios servicios) {
        this.servicios = servicios;
    }

    /** Aumenta existencias, genera el movimiento, avisa al almacén y devuelve el comprobante. */
    public String ejecutar(Producto producto, int cantidad) {
        producto.aumentarExistencia(cantidad);

        // Factory Method: la fábrica de entrada crea el movimiento correcto.
        MovimientoInventario movimiento = new FabricaEntrada()
                .crear(producto.getCodigo(), cantidad, "Recepción de mercancía");

        // Singleton: configuración única de la empresa.
        String empresa = ConfiguracionSistema.obtenerInstancia().getEmpresa();

        // Abstract Factory: notificador y comprobante de la misma familia.
        servicios.crearNotificador().enviar("Almacén", "Entrada registrada para " + producto.getNombre());
        return servicios.crearGeneradorComprobante().generar(empresa + " - Entrada",
                movimiento + "\nExistencia actual: " + producto.getExistencia());
    }
}
