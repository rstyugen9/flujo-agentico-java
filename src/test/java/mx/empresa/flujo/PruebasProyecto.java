package mx.empresa.flujo;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import mx.empresa.flujo.agentes.*;
import mx.empresa.flujo.casosuso.*;
import mx.empresa.flujo.modelo.*;
import mx.empresa.flujo.patrones.abstractfactory.*;
import mx.empresa.flujo.patrones.builder.PedidoBuilder;
import mx.empresa.flujo.patrones.factorymethod.*;
import mx.empresa.flujo.patrones.singleton.ConfiguracionSistema;

/**
 * Pruebas automáticas sin dependencias externas (no requiere JUnit).
 * Cada prueba se registra con {@link #probar}; al final se comparan aprobadas vs. total.
 */
public class PruebasProyecto {

    private static int aprobadas = 0; // Pruebas que pasaron
    private static int total = 0;     // Pruebas ejecutadas

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        // ---- Singleton ----
        probar("Singleton: siempre devuelve la misma instancia",
                () -> exigir(ConfiguracionSistema.obtenerInstancia() == ConfiguracionSistema.obtenerInstancia()));
        probar("Singleton: conserva los datos de la empresa",
                () -> exigir("MXN".equals(ConfiguracionSistema.obtenerInstancia().getMoneda())));

        // ---- Prototype ----
        probar("Prototype: la copia es independiente del original", () -> {
            Producto original = new Producto("X", "Té", 10, 7);
            Producto copia = original.clonarConExistencia(2);
            copia.disminuirExistencia(1);
            exigir(original.getExistencia() == 7 && copia.getExistencia() == 1);
        });
        probar("Prototype: clonar() genera un objeto distinto con los mismos datos", () -> {
            Producto original = new Producto("X", "Té", 10, 7);
            Producto copia = original.clonar();
            exigir(copia != original && copia.getCodigo().equals("X") && copia.getExistencia() == 7);
        });

        // ---- Factory Method ----
        probar("Factory Method: crea movimiento de entrada",
                () -> exigir(new FabricaEntrada().crear("X", 2, "prueba").tipo().equals("ENTRADA")));
        probar("Factory Method: crea movimiento de salida",
                () -> exigir(new FabricaSalida().crear("X", 2, "prueba").tipo().equals("SALIDA")));

        // ---- Abstract Factory ----
        probar("Abstract Factory: familia de consola completa", () -> {
            FabricaServicios f = new FabricaServiciosConsola();
            exigir(f.crearNotificador() != null && f.crearGeneradorComprobante().generar("T", "D").contains("D"));
        });
        probar("Abstract Factory: la familia formal produce otro formato", () -> {
            String consola = new FabricaServiciosConsola().crearGeneradorComprobante().generar("T", "D");
            String formal = new FabricaServiciosFormal().crearGeneradorComprobante().generar("T", "D");
            exigir(!consola.equals(formal) && formal.contains("COMPROBANTE OFICIAL"));
        });

        // ---- Builder ----
        probar("Builder: construye un pedido y calcula el total", () -> {
            Producto p = new Producto("X", "Té", 10, 5);
            Pedido o = new PedidoBuilder().conFolio("F1").paraCliente("Eva").conProducto(p).conCantidad(3).construir();
            exigir(o.total() == 30.0);
        });
        probar("Builder: rechaza pedidos incompletos", () -> {
            try {
                new PedidoBuilder().conFolio("F1").construir();
                exigir(false);
            } catch (IllegalStateException esperado) { /* comportamiento correcto */ }
        });

        // ---- Casos de uso ----
        probar("Caso de uso: la entrada aumenta el inventario", () -> {
            Producto p = new Producto("X", "Té", 10, 4);
            new RegistrarEntradaInventario(new FabricaServiciosConsola()).ejecutar(p, 3);
            exigir(p.getExistencia() == 7);
        });
        probar("Caso de uso: el pedido descuenta el inventario", () -> {
            Producto p = new Producto("X", "Té", 10, 4);
            String s = new RegistrarPedidoCliente(new FabricaServiciosConsola()).ejecutar("F1", "Eva", p, 2);
            exigir(p.getExistencia() == 2 && s.contains("Pedido F1"));
        });
        probar("Caso de uso: no se vende más de lo disponible", () -> {
            Producto p = new Producto("X", "Té", 10, 1);
            try {
                new RegistrarPedidoCliente(new FabricaServiciosConsola()).ejecutar("F1", "Eva", p, 5);
                exigir(false);
            } catch (IllegalArgumentException esperado) { exigir(p.getExistencia() == 1); }
        });

        // ---- Flujo agéntico ----
        probar("Agente Analista: reconoce pedido y entrada", () -> {
            AgenteAnalista a = new AgenteAnalista();
            exigir(a.analizar("pedido|F1|Eva|X|2").tipo() == TipoCasoUso.PEDIDO
                    && a.analizar("entrada|X|2|Compra").tipo() == TipoCasoUso.ENTRADA
                    && a.analizar("hola").tipo() == TipoCasoUso.NO_RECONOCIDO);
        });
        probar("Flujo agéntico: procesa una entrada", () -> {
            Producto p = new Producto("X", "Té", 10, 4);
            String s = new OrquestadorAgentes(p).procesar("entrada|X|2|Reposición");
            exigir(p.getExistencia() == 6 && s.contains("Entrada"));
        });
        probar("Flujo agéntico: procesa un pedido con la familia formal", () -> {
            Producto p = new Producto("X", "Té", 10, 4);
            String s = new OrquestadorAgentes(p, new FabricaServiciosFormal()).procesar("pedido|F9|Eva|X|3");
            exigir(p.getExistencia() == 1 && s.contains("COMPROBANTE OFICIAL"));
        });
        probar("Flujo agéntico: cantidad no numérica da error claro", () -> {
            Producto p = new Producto("X", "Té", 10, 4);
            try {
                new OrquestadorAgentes(p).procesar("entrada|X|abc|Compra");
                exigir(false);
            } catch (IllegalArgumentException e) { exigir(e.getMessage().contains("número entero")); }
        });

        System.out.println("Pruebas aprobadas: " + aprobadas + "/" + total);
        if (aprobadas != total) {
            throw new AssertionError("Hay pruebas fallidas.");
        }
    }

    /** Ejecuta una prueba y registra su resultado sin detener las demás. */
    private static void probar(String nombre, Runnable accion) {
        total++;
        try {
            accion.run();
            aprobadas++;
            System.out.println("[APROBADA] " + nombre);
        } catch (Throwable e) {
            System.err.println("[FALLIDA] " + nombre + ": " + e);
        }
    }

    /** Aserción mínima: falla si la condición no se cumple. */
    private static void exigir(boolean condicion) {
        if (!condicion) {
            throw new AssertionError("La condición esperada no se cumplió.");
        }
    }
}
