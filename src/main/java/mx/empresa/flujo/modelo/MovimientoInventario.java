package mx.empresa.flujo.modelo;

/**
 * Registro inmutable de un movimiento de inventario (ENTRADA o SALIDA).
 * Es el producto que crean las fábricas del patrón FACTORY METHOD.
 */
public record MovimientoInventario(String tipo, String codigo, int cantidad, String descripcion) {

    @Override
    public String toString() {
        return tipo + " | Producto: " + codigo + " | Cantidad: " + cantidad + " | " + descripcion;
    }
}
