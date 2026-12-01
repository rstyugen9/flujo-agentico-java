package mx.empresa.flujo.patrones.abstractfactory;

/** Producto abstracto A de la familia de servicios: envía avisos a una persona o área. */
public interface Notificador {

    /** Envía un mensaje al destinatario indicado. */
    void enviar(String destinatario, String mensaje);
}
