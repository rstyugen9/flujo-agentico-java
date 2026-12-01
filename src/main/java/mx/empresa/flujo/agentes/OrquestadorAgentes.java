package mx.empresa.flujo.agentes;

import mx.empresa.flujo.modelo.Producto;
import mx.empresa.flujo.patrones.abstractfactory.FabricaServicios;
import mx.empresa.flujo.patrones.abstractfactory.FabricaServiciosConsola;

/**
 * Orquestador del flujo agéntico: coordina a los cuatro agentes en orden
 * Analista -> Diseñador -> Constructor -> Validador.
 */
public class OrquestadorAgentes {

    private final AgenteAnalista analista = new AgenteAnalista();
    private final AgenteDisenador disenador = new AgenteDisenador();
    private final AgenteConstructor constructor;
    private final AgenteValidador validador = new AgenteValidador();

    /** Usa la familia de servicios de consola por omisión. */
    public OrquestadorAgentes(Producto producto) {
        this(producto, new FabricaServiciosConsola());
    }

    /** Permite elegir la familia de servicios (Abstract Factory). */
    public OrquestadorAgentes(Producto producto, FabricaServicios servicios) {
        this.constructor = new AgenteConstructor(producto, servicios);
    }

    /** Procesa una solicitud de texto y devuelve el resultado para el usuario. */
    public String procesar(String solicitud) {
        System.out.println("[AGENTE ANALISTA] Interpretando solicitud...");
        PlanCasoUso plan = analista.analizar(solicitud);

        System.out.println("[AGENTE DISEÑADOR] " + disenador.disenar(plan));
        if (plan.tipo() == TipoCasoUso.NO_RECONOCIDO) {
            return "Formato no reconocido. Consulta el README.";
        }

        System.out.println("[AGENTE CONSTRUCTOR] Ejecutando caso de uso...");
        String resultado = constructor.construir(plan);

        System.out.println("[AGENTE VALIDADOR] Validando resultado...");
        if (!validador.validar(plan, resultado)) {
            throw new IllegalStateException("Resultado no válido.");
        }
        System.out.println("[AGENTE VALIDADOR] Validación correcta.");
        return resultado;
    }
}
