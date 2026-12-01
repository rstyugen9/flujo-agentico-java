package mx.empresa.flujo.patrones.factorymethod;

import mx.empresa.flujo.modelo.MovimientoInventario;

/** Creador concreto: produce movimientos de tipo ENTRADA (mercancía que llega). */
public class FabricaEntrada extends FabricaMovimiento {

    @Override
    public MovimientoInventario crear(String codigo, int cantidad, String descripcion) {
        return new MovimientoInventario("ENTRADA", codigo, cantidad, descripcion);
    }
}
