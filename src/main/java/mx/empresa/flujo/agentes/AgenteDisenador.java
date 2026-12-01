package mx.empresa.flujo.agentes;

/** AGENTE 2 - Diseñador: decide qué patrones creacionales intervienen en cada caso de uso. */
public class AgenteDisenador {

    public String disenar(PlanCasoUso plan) {
        return switch (plan.tipo()) {
            case ENTRADA -> "Entrada: Factory Method + Abstract Factory + Singleton";
            case PEDIDO -> "Pedido: Prototype + Builder + Factory Method + Abstract Factory + Singleton";
            default -> "Solicitud no reconocida";
        };
    }
}
