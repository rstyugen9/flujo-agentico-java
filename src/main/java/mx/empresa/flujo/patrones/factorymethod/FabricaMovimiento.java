package mx.empresa.flujo.patrones.factorymethod;

import mx.empresa.flujo.modelo.MovimientoInventario;

/**
 * PATRÓN FACTORY METHOD: clase creadora abstracta.
 * Declara el método de fábrica {@code crear}; las subclases deciden qué tipo
 * de movimiento se produce.
 */
public abstract class FabricaMovimiento {

    /** Método de fábrica: las subclases concretas lo implementan. */
    public abstract MovimientoInventario crear(String codigo, int cantidad, String descripcion);
}
