package mx.empresa.flujo.modelo;

import java.util.Locale;
import mx.empresa.flujo.patrones.prototype.Prototipo;

/**
 * Producto del inventario.
 * Participa en el patrón PROTOTYPE: implementa {@link Prototipo} para poder
 * copiarse sin compartir su existencia (que es un dato mutable).
 */
public class Producto implements Prototipo<Producto> {

    private final String codigo;      // Identificador único del producto
    private final String nombre;      // Nombre comercial
    private final double precio;      // Precio unitario en la moneda de la empresa
    private int existencia;           // Unidades disponibles (cambia con entradas y salidas)

    /** Crea un producto validando que todos sus datos sean coherentes. */
    public Producto(String codigo, String nombre, double precio, int existencia) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank()
                || precio < 0 || existencia < 0) {
            throw new IllegalArgumentException("Datos de producto inválidos.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.existencia = existencia;
    }

    /** PROTOTYPE: copia exacta del producto (misma existencia, objeto distinto). */
    @Override
    public Producto clonar() {
        return new Producto(codigo, nombre, precio, existencia);
    }

    /** PROTOTYPE: copia del producto con otra existencia (usada en el detalle del pedido). */
    public Producto clonarConExistencia(int cantidad) {
        return new Producto(codigo, nombre, precio, cantidad);
    }

    /** Suma unidades al inventario; la cantidad debe ser positiva. */
    public void aumentarExistencia(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida.");
        }
        existencia += cantidad;
    }

    /** Resta unidades al inventario; no permite dejar existencias negativas. */
    public void disminuirExistencia(int cantidad) {
        if (cantidad <= 0 || cantidad > existencia) {
            throw new IllegalArgumentException("Existencia insuficiente.");
        }
        existencia -= cantidad;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getExistencia() { return existencia; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " | $" + String.format(Locale.US, "%.2f", precio)
                + " | Existencia: " + existencia;
    }
}
