package mx.empresa.flujo.agentes;

import mx.empresa.flujo.casosuso.RegistrarEntradaInventario;
import mx.empresa.flujo.casosuso.RegistrarPedidoCliente;
import mx.empresa.flujo.modelo.Producto;
import mx.empresa.flujo.patrones.abstractfactory.FabricaServicios;

/** AGENTE 3 - Constructor: ejecuta el caso de uso que el Diseñador eligió. */
public class AgenteConstructor {

    private final Producto producto;          // Producto sobre el que se opera
    private final FabricaServicios servicios; // Familia de servicios a usar

    public AgenteConstructor(Producto producto, FabricaServicios servicios) {
        this.producto = producto;
        this.servicios = servicios;
    }

    /** Ejecuta el caso de uso y devuelve el comprobante generado. */
    public String construir(PlanCasoUso plan) {
        if (plan.tipo() == TipoCasoUso.NO_RECONOCIDO) {
            throw new IllegalArgumentException("Caso de uso desconocido.");
        }
        if (!producto.getCodigo().equals(plan.datos().get("codigo"))) {
            throw new IllegalArgumentException("Código de producto incorrecto.");
        }
        int cantidad = convertirCantidad(plan.datos().get("cantidad"));

        return switch (plan.tipo()) {
            case ENTRADA -> new RegistrarEntradaInventario(servicios).ejecutar(producto, cantidad);
            case PEDIDO -> new RegistrarPedidoCliente(servicios).ejecutar(
                    plan.datos().get("folio"), plan.datos().get("cliente"), producto, cantidad);
            default -> throw new IllegalArgumentException("Caso de uso no soportado.");
        };
    }

    /** Convierte el texto a entero con un mensaje de error claro en español. */
    private int convertirCantidad(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("La cantidad debe ser un número entero.");
        }
    }
}
