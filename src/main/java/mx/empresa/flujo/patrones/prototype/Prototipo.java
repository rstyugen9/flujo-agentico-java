package mx.empresa.flujo.patrones.prototype;

/**
 * PATRÓN PROTOTYPE: contrato para objetos que saben copiarse a sí mismos.
 * Se usa una interfaz propia en lugar de {@code Cloneable} para evitar sus problemas
 * conocidos (copia superficial y excepciones comprobadas).
 *
 * @param <T> tipo del objeto que se copia
 */
public interface Prototipo<T> {

    /** Devuelve una copia independiente del objeto actual. */
    T clonar();
}
