# Flujo agéntico

Un **orquestador** coordina cuatro agentes con responsabilidad única. El flujo es local y determinista (no usa APIs de IA).

| # | Agente | Entrada | Salida | Patrones que decide |
|---|---|---|---|---|
| 1 | `AgenteAnalista` | Texto de la solicitud | `PlanCasoUso` | — |
| 2 | `AgenteDisenador` | `PlanCasoUso` | Estrategia de patrones | Selecciona los patrones por caso |
| 3 | `AgenteConstructor` | `PlanCasoUso` | Comprobante | Ejecuta el caso de uso |
| 4 | `AgenteValidador` | Plan + resultado | `true/false` | — |

## Formatos de solicitud
```text
entrada|codigo|cantidad|descripcion
pedido|folio|cliente|codigo|cantidad
```

## Manejo de errores
| Situación | Respuesta |
|---|---|
| Formato desconocido | "Formato no reconocido" (el flujo se detiene tras el Diseñador) |
| Código de producto distinto | `Código de producto incorrecto.` |
| Cantidad no numérica | `La cantidad debe ser un número entero.` |
| Cantidad mayor a la existencia | `No hay existencias suficientes.` |

Ver `uml/diagrama_secuencia.png` y `uml/diagrama_flujo_agentico.png`.
