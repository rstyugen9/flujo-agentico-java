package mx.empresa.flujo.agentes;

import java.util.HashMap;
import java.util.Map;

/**
 * AGENTE 1 - Analista: interpreta el texto de la solicitud y extrae sus parámetros.
 * Formatos admitidos:
 *   entrada|codigo|cantidad|descripcion
 *   pedido|folio|cliente|codigo|cantidad
 */
public class AgenteAnalista {

    public PlanCasoUso analizar(String solicitud) {
        String[] partes = solicitud.split("\\|", -1); // -1 conserva campos vacíos al final
        Map<String, String> datos = new HashMap<>();

        if (partes.length == 4 && partes[0].equalsIgnoreCase("entrada")) {
            datos.put("codigo", partes[1].trim());
            datos.put("cantidad", partes[2].trim());
            datos.put("descripcion", partes[3].trim());
            return new PlanCasoUso(TipoCasoUso.ENTRADA, datos);
        }
        if (partes.length == 5 && partes[0].equalsIgnoreCase("pedido")) {
            datos.put("folio", partes[1].trim());
            datos.put("cliente", partes[2].trim());
            datos.put("codigo", partes[3].trim());
            datos.put("cantidad", partes[4].trim());
            return new PlanCasoUso(TipoCasoUso.PEDIDO, datos);
        }
        return new PlanCasoUso(TipoCasoUso.NO_RECONOCIDO, datos);
    }
}
