# Arquitectura del proyecto

El código se organiza por **responsabilidad**, con un paquete por cada patrón creacional.

| Paquete (`mx.empresa.flujo...`) | Contenido | Responsabilidad |
|---|---|---|
| (raíz) | `Main` | Interfaz de consola |
| `modelo` | `Producto`, `Pedido`, `MovimientoInventario` | Datos del negocio |
| `patrones.singleton` | `ConfiguracionSistema` | Configuración única |
| `patrones.factorymethod` | `FabricaMovimiento`, `FabricaEntrada`, `FabricaSalida` | Creación de movimientos |
| `patrones.abstractfactory` | `FabricaServicios`, `FabricaServiciosConsola`, `FabricaServiciosFormal`, `Notificador`, `GeneradorComprobante` | Familias de servicios |
| `patrones.builder` | `PedidoBuilder` | Armado y validación de pedidos |
| `patrones.prototype` | `Prototipo` | Contrato de copia |
| `casosuso` | `RegistrarEntradaInventario`, `RegistrarPedidoCliente` | Lógica de cada caso de uso |
| `agentes` | `AgenteAnalista`, `AgenteDisenador`, `AgenteConstructor`, `AgenteValidador`, `OrquestadorAgentes`, `PlanCasoUso`, `TipoCasoUso` | Flujo agéntico |

## Dependencias
`Main` → `agentes` → `casosuso` → (`modelo` + `patrones`). Los patrones nunca dependen de los agentes ni de los casos de uso.

## Decisiones de diseño
- **Inyección de la familia de servicios:** los casos de uso reciben una `FabricaServicios`; con `FabricaServiciosFormal` el comportamiento cambia sin tocar su código.
- **Prototype con interfaz propia** (`Prototipo<T>`) en vez de `Cloneable`, para evitar copias superficiales.
- **Singleton eager:** simple y seguro con varios hilos.
- **Sin dependencias externas:** compila con el JDK estándar; las pruebas no requieren JUnit.

## Diagramas
Imágenes en `documentacion/uml/` (`diagrama_clases.png`, `diagrama_paquetes.png`, `diagrama_casos_de_uso.png`, `diagrama_secuencia.png`, `diagrama_flujo_agentico.png`) y fuentes editables `.puml` y Graphviz.
