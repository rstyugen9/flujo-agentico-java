package mx.empresa.flujo.patrones.abstractfactory;

/** Producto abstracto B de la familia de servicios: construye el texto de un comprobante. */
public interface GeneradorComprobante {

    /** Devuelve el comprobante formateado con el título y el detalle dados. */
    String generar(String titulo, String detalle);
}
