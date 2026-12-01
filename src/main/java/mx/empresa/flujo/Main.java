package mx.empresa.flujo;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import mx.empresa.flujo.agentes.OrquestadorAgentes;
import mx.empresa.flujo.modelo.Producto;

/** Aplicación de consola: inventario y pedidos de una pequeña empresa. */
public class Main {

    public static void main(String[] args) {
        // Fuerza UTF-8 para que acentos y la ñ se vean bien en cualquier terminal.
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        Producto arroz = new Producto("P001", "Arroz de 1 kg", 25.50, 20);
        OrquestadorAgentes flujo = new OrquestadorAgentes(arroz);

        System.out.println("SISTEMA DE INVENTARIO Y PEDIDOS");
        System.out.println("Producto inicial: " + arroz);
        System.out.println("Ejemplos de solicitud:");
        System.out.println(" entrada|P001|10|Compra a proveedor");
        System.out.println(" pedido|PED-001|Ana Lopez|P001|2");
        System.out.println("Escribe salir para terminar.");

        try (Scanner lector = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (true) {
                System.out.print("\nSolicitud: ");
                if (!lector.hasNextLine()) break; // Fin de entrada (Ctrl+D / tubería)
                String solicitud = lector.nextLine().trim();
                if (solicitud.equalsIgnoreCase("salir")) break;
                try {
                    System.out.println(flujo.procesar(solicitud));
                    System.out.println("Existencia actual: " + arroz.getExistencia());
                } catch (RuntimeException error) {
                    System.out.println("No se pudo completar: " + error.getMessage());
                }
            }
        }
    }
}
