package mx.empresa.flujo.agentes;

import java.util.Map;

/**
 * Plan que el Analista entrega a los demás agentes: qué caso de uso es y con qué datos.
 *
 * @param tipo  caso de uso identificado
 * @param datos parámetros extraídos de la solicitud (codigo, cantidad, folio, ...)
 */
public record PlanCasoUso(TipoCasoUso tipo, Map<String, String> datos) { }
