package mx.empresa.flujo.modelo;

import java.util.Locale;

/**
 * Pedido de un cliente. Es el objeto complejo que ensambla el patrón BUILDER
 * (ver {@code PedidoBuilder}).
 */
public record Pedido(String folio, String cliente, Producto producto, int cantidad) {

    /** Total a pagar = precio unitario × cantidad. */
    public double total() {
        return producto.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return "Pedido " + folio + " | Cliente: " + cliente + " | Producto: " + producto.getNombre()
                + " | Cantidad: " + cantidad + " | Total: $" + String.format(Locale.US, "%.2f", total());
    }
}
