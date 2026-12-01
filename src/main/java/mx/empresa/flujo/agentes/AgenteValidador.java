package mx.empresa.flujo.agentes;

/** AGENTE 4 - Validador: comprueba que la solicitud fue reconocida y que hay resultado. */
public class AgenteValidador {

    public boolean validar(PlanCasoUso plan, String resultado) {
        return plan.tipo() != TipoCasoUso.NO_RECONOCIDO && resultado != null && !resultado.isBlank();
    }
}
