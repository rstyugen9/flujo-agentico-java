# Definición conceptual de los patrones creacionales

Los patrones creacionales abstraen el proceso de instanciación: responden a *quién crea el objeto, cómo y cuántas veces*. Infografía: `../infografia_patrones.pdf`.

## 1. Singleton
**Definición:** restringe una clase a una sola instancia y ofrece un punto de acceso global.
**Clase:** `patrones/singleton/ConfiguracionSistema.java` — datos únicos de la empresa.
**Estructura:** constructor privado + atributo estático + `obtenerInstancia()`.
**Usado en:** ambos casos de uso.

## 2. Factory Method
**Definición:** define un método de creación y delega en subclases la clase concreta a instanciar.
**Clases:** `FabricaMovimiento` (creador), `FabricaEntrada` y `FabricaSalida` (creadores concretos), `MovimientoInventario` (producto).
**Usado en:** entrada (movimiento ENTRADA) y pedido (movimiento SALIDA).

## 3. Abstract Factory
**Definición:** interfaz para crear familias de objetos relacionados sin conocer sus clases concretas.
**Clases:** `FabricaServicios`; familias `FabricaServiciosConsola` y `FabricaServiciosFormal`; productos `Notificador` y `GeneradorComprobante`.
**Usado en:** ambos casos de uso; la familia se elige al crear el orquestador.

## 4. Builder
**Definición:** separa la construcción de un objeto complejo de su representación y lo arma por pasos.
**Clase:** `PedidoBuilder` — `conFolio`, `paraCliente`, `conProducto`, `conCantidad`, `construir` (valida).
**Usado en:** registrar pedido.

## 5. Prototype
**Definición:** crea objetos copiando un prototipo existente.
**Clases:** `Prototipo<T>` y `Producto` (`clonar`, `clonarConExistencia`).
**Usado en:** registrar pedido; la copia no comparte la existencia mutable del original.

## Patrones por caso de uso
| Caso de uso | Singleton | Factory Method | Abstract Factory | Builder | Prototype |
|---|:-:|:-:|:-:|:-:|:-:|
| Registrar entrada | ✔ | ✔ | ✔ | | |
| Registrar pedido | ✔ | ✔ | ✔ | ✔ | ✔ |
