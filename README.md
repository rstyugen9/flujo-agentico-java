# Flujo agéntico en Java: inventario y pedidos

**Alumno:** Carlos  
**Carrera:** INGENIERÍA EN SOFTWARE  
**Docente:** ERICK RENATO VEGA CERON  
**Grupo:** 25A  
**Fecha:** 30 de noviembre de 2026

## 1. Descripción
Proyecto académico basado en una pequeña empresa que necesita registrar entradas de inventario y pedidos de clientes. Un flujo agéntico local coordina cuatro agentes: Analista, Diseñador, Constructor y Validador. Cada agente tiene una responsabilidad delimitada.

El flujo es determinista y no depende de servicios externos ni de una API de IA. Se denomina agéntico porque separa el análisis, planificación, ejecución y validación en agentes especializados que colaboran mediante un orquestador.

## 2. Los cinco patrones creacionales
| Patrón | Clases | Aplicación |
|---|---|---|
| Singleton | `ConfiguracionSistema` | Una configuración única de empresa |
| Factory Method | `FabricaMovimiento`, `FabricaEntrada`, `FabricaSalida` | Crear movimientos de entrada y salida |
| Abstract Factory | `FabricaServicios`, `FabricaServiciosConsola`, `FabricaServiciosFormal` | Familias de notificador + comprobante intercambiables |
| Builder | `PedidoBuilder` | Construir pedidos paso a paso con validación |
| Prototype | `Prototipo`, `Producto.clonar` / `clonarConExistencia` | Copiar datos de producto sin compartir la existencia mutable |

## 3. Casos de uso
- **Registrar entrada de inventario:** aumenta las existencias, genera un movimiento de entrada y emite un comprobante.
- **Registrar pedido de cliente:** valida las existencias, clona el producto, construye el pedido, genera la salida y descuenta las unidades.

## 4. Flujo agéntico
1. **Analista:** interpreta la solicitud y extrae parámetros.
2. **Diseñador:** determina el caso de uso y los patrones que se aplicarán.
3. **Constructor:** ejecuta el caso de uso.
4. **Validador:** comprueba que la solicitud sea reconocida y que exista un resultado.

Ver `documentacion/uml/flujo_agentico.puml`.

## 5. Estructura de carpetas
```text
Proyecto_Flujo_Agentico_Java/
├── src/
│   ├── main/java/mx/empresa/flujo/
│   │   ├── Main.java                      # Aplicación de consola
│   │   ├── modelo/                        # Producto, Pedido, MovimientoInventario
│   │   ├── patrones/
│   │   │   ├── singleton/                 # ConfiguracionSistema
│   │   │   ├── factorymethod/             # FabricaMovimiento, FabricaEntrada, FabricaSalida
│   │   │   ├── abstractfactory/           # FabricaServicios (+ consola y formal), productos
│   │   │   ├── builder/                   # PedidoBuilder
│   │   │   └── prototype/                 # Prototipo
│   │   ├── casosuso/                      # RegistrarEntradaInventario, RegistrarPedidoCliente
│   │   └── agentes/                       # Analista, Diseñador, Constructor, Validador, Orquestador
│   └── test/java/mx/empresa/flujo/
│       └── PruebasProyecto.java           # 17 pruebas automáticas
├── scripts/                               # compilar_y_probar (.sh y .ps1)
├── documentacion/
│   ├── uml/                               # Diagramas (.png) y fuentes (.puml, Graphviz)
│   ├── patrones/RESUMEN_PATRONES.md       # Definición conceptual de cada patrón
│   ├── infografia_patrones.pdf / .png     # Infografía conceptual
│   ├── ARQUITECTURA.md                    # Paquetes y decisiones de diseño
│   ├── FLUJO_AGENTICO.md                  # Agentes, formatos y errores
│   ├── INSTALACION_Y_PRUEBAS.md           # Guía de compilación y pruebas
│   ├── RESULTADO_PRUEBAS.txt              # Evidencia de las pruebas
│   └── EJEMPLO_EJECUCION.txt              # Sesión de ejemplo de la aplicación
├── README.md
└── .gitignore
```

## 6. Requisitos
- JDK 17 o superior.
- Terminal, PowerShell o VS Code.
- Sin dependencias externas.

## 7. Compilar y ejecutar
Desde la raíz del proyecto, en **Windows PowerShell**:
```powershell
$archivos = Get-ChildItem -Recurse src/main/java -Filter *.java
javac -encoding UTF-8 -d salida $archivos.FullName
java -cp salida mx.empresa.flujo.Main
```
En **Linux/macOS**:
```bash
mkdir -p salida
javac -encoding UTF-8 -d salida $(find src/main/java -name '*.java')
java -cp salida mx.empresa.flujo.Main
```

## 8. Solicitudes de ejemplo
Entrada de inventario:
```text
entrada|P001|10|Compra a proveedor
```
Pedido de cliente:
```text
pedido|PED-001|Ana Lopez|P001|2
```
Los campos se separan con `|`. Para usar el comprobante formal, crea el orquestador con `new OrquestadorAgentes(producto, new FabricaServiciosFormal())`. El producto de demostración es `P001`, con 20 unidades iniciales. Escribe `salir` para cerrar.

## 9. Ejecutar pruebas
PowerShell:
```powershell
$archivos = Get-ChildItem -Recurse src/main/java,src/test/java -Filter *.java
javac -encoding UTF-8 -d salida $archivos.FullName
java -cp salida mx.empresa.flujo.PruebasProyecto
```
Linux/macOS:
```bash
mkdir -p salida
javac -encoding UTF-8 -d salida $(find src/main/java src/test/java -name '*.java')
java -cp salida mx.empresa.flujo.PruebasProyecto
```
Resultado esperado: `Pruebas aprobadas: 17/17`. Atajo: `bash scripts/compilar_y_probar.sh` (Linux/macOS) o `scripts/compilar_y_probar.ps1` (Windows).

## 10. Diagramas y documentación
Diagramas UML (en `documentacion/uml/`):
- `diagrama_clases.png` / `.puml`: clases, patrones y relaciones.
- `diagrama_paquetes.png` / `.puml`: organización y dependencias.
- `diagrama_casos_de_uso.png` / `.puml`: actores y casos de uso.
- `diagrama_secuencia.png` y `flujo_agentico.puml`: colaboración de los agentes.
- `diagrama_flujo_agentico.png`: vista general del flujo.

Documentos: `patrones/RESUMEN_PATRONES.md`, `infografia_patrones.pdf`, `ARQUITECTURA.md`, `FLUJO_AGENTICO.md`, `INSTALACION_Y_PRUEBAS.md`.

![Diagrama de clases](documentacion/uml/diagrama_clases.png)

## 11. Publicar en GitHub
Desde la carpeta raíz:
```bash
git init
git add .
git commit -m "Implementa flujo agentico y cinco patrones creacionales en Java"
git branch -M main
git remote add origin URL_DE_TU_REPOSITORIO
git push -u origin main
```
Reemplaza `URL_DE_TU_REPOSITORIO` por la dirección real del repositorio. No se ha publicado remotamente porque no se proporcionó la URL ni acceso al repositorio.
