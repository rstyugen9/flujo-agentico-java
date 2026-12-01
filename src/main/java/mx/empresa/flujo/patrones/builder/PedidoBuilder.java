package mx.empresa.flujo.patrones.builder;

import mx.empresa.flujo.modelo.Pedido;
import mx.empresa.flujo.modelo.Producto;

/**
 * PATRÓN BUILDER.
 * Ensambla un {@link Pedido} paso a paso (interfaz fluida) y valida que estén
 * todos los datos obligatorios antes de crearlo.
 */
public class PedidoBuilder {

    private String folio;
    private String cliente;
    private Producto producto;
    private int cantidad;

    /** Paso 1: asigna el folio del pedido. */
    public PedidoBuilder conFolio(String folio) { this.folio = folio; return this; }

    /** Paso 2: asigna el nombre del cliente. */
    public PedidoBuilder paraCliente(String cliente) { this.cliente = cliente; return this; }

    /** Paso 3: asigna el producto pedido. */
    public PedidoBuilder conProducto(Producto producto) { this.producto = producto; return this; }

    /** Paso 4: asigna la cantidad de unidades. */
    public PedidoBuilder conCantidad(int cantidad) { this.cantidad = cantidad; return this; }

    /** Paso final: valida los datos y devuelve el pedido terminado. */
    public Pedido construir() {
        if (folio == null || folio.isBlank() || cliente == null || cliente.isBlank()
                || producto == null || cantidad <= 0) {
            throw new IllegalStateException("Faltan datos obligatorios o la cantidad no es válida.");
        }
        return new Pedido(folio, cliente, producto, cantidad);
    }
}
