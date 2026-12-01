package mx.empresa.flujo.casosuso;

import mx.empresa.flujo.modelo.MovimientoInventario;
import mx.empresa.flujo.modelo.Pedido;
import mx.empresa.flujo.modelo.Producto;
import mx.empresa.flujo.patrones.abstractfactory.FabricaServicios;
import mx.empresa.flujo.patrones.builder.PedidoBuilder;
import mx.empresa.flujo.patrones.factorymethod.FabricaSalida;
import mx.empresa.flujo.patrones.singleton.ConfiguracionSistema;

/**
 * CASO DE USO 2: registrar el pedido de un cliente y descontar el inventario.
 * Patrones aplicados: Prototype + Builder + Factory Method + Abstract Factory + Singleton.
 */
public class RegistrarPedidoCliente {

    private final FabricaServicios servicios; // Familia de servicios inyectada (Abstract Factory)

    public RegistrarPedidoCliente(FabricaServicios servicios) {
        this.servicios = servicios;
    }

    /** Valida existencias, construye el pedido, registra la salida y devuelve el comprobante. */
    public String ejecutar(String folio, String cliente, Producto base, int cantidad) {
        if (cantidad <= 0 || cantidad > base.getExistencia()) {
            throw new IllegalArgumentException("No hay existencias suficientes.");
        }

        // Prototype: copia independiente del producto para el detalle del pedido.
        Producto copia = base.clonarConExistencia(cantidad);

        // Builder: el pedido se arma por etapas y se valida al construirlo.
        Pedido pedido = new PedidoBuilder().conFolio(folio).paraCliente(cliente)
                .conProducto(copia).conCantidad(cantidad).construir();

        // Factory Method: la fábrica de salida crea el movimiento asociado.
        MovimientoInventario movimiento = new FabricaSalida()
                .crear(base.getCodigo(), cantidad, "Salida por pedido " + folio);

        base.disminuirExistencia(cantidad); // Se descuenta del producto original, no de la copia.

        // Singleton: nombre de la empresa y moneda para el comprobante.
        ConfiguracionSistema config = ConfiguracionSistema.obtenerInstancia();

        // Abstract Factory: servicios compatibles para avisar y emitir el comprobante.
        servicios.crearNotificador().enviar(cliente, "Tu pedido " + folio + " fue registrado.");
        return servicios.crearGeneradorComprobante().generar(config.getEmpresa() + " - Comprobante de pedido",
                pedido + " (" + config.getMoneda() + ")\n" + movimiento
                        + "\nExistencia restante: " + base.getExistencia());
    }
}
