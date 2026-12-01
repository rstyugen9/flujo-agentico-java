package mx.empresa.flujo.patrones.factorymethod;

import mx.empresa.flujo.modelo.MovimientoInventario;

/** Creador concreto: produce movimientos de tipo SALIDA (mercancía que se entrega). */
public class FabricaSalida extends FabricaMovimiento {

    @Override
    public MovimientoInventario crear(String codigo, int cantidad, String descripcion) {
        return new MovimientoInventario("SALIDA", codigo, cantidad, descripcion);
    }
}
