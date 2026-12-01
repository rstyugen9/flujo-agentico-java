# Instalación y pruebas

## Requisitos
JDK 17 o superior (`java -version` y `javac -version`). Sin dependencias externas.

## Compilar y probar con un solo comando
- Linux/macOS: `bash scripts/compilar_y_probar.sh`
- Windows: `powershell -File scripts/compilar_y_probar.ps1`

Resultado esperado: `Pruebas aprobadas: 17/17`. Evidencia: `RESULTADO_PRUEBAS.txt`. Ejemplo de sesión: `EJEMPLO_EJECUCION.txt`.

## Qué verifican las 17 pruebas
| Área | Pruebas |
|---|---|
| Singleton | misma instancia; datos de la empresa |
| Prototype | copia independiente; `clonar()` |
| Factory Method | entrada; salida |
| Abstract Factory | familia consola; familia formal con otro formato |
| Builder | cálculo del total; rechazo de pedidos incompletos |
| Casos de uso | entrada aumenta stock; pedido descuenta stock; no se vende más de lo disponible |
| Flujo agéntico | Analista; entrada; pedido con familia formal; cantidad no numérica |

## Reglas de validación
Cantidades positivas y enteras; no se vende más de lo disponible; el código de producto debe coincidir; el pedido requiere folio, cliente, producto y cantidad.
