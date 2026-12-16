# Juego de la Vida

Trabajo Practico Especial (modalidad libre) de Programacion 2. Implementacion en Java del Juego de la Vida con programacion orientada a objetos y soporte para nuevos estados sin modificar las clases base.

## Compilacion y ejecucion

Desde la carpeta raiz del proyecto:

```bash
javac -d bin src/modelo/*.java src/vista/*.java src/Main.java
java -cp bin Main
```

En Windows (PowerShell o CMD):

```powershell
javac -d bin src\modelo\*.java src\vista\*.java src\Main.java
java -cp bin Main
```

## Uso

Al iniciar el programa se muestra un menu por consola donde se puede elegir:

1. Modo de juego:
   - **Clasico**: celdas Vivas (`O`) y Muertas (`.`).
   - **Extendido**: agrega celdas Enfermas (`E`) y Latentes (`X`), y las celdas vivas tienen un 25% de probabilidad de enfermarse en cada generacion.
2. Estado inicial:
   - Cargar desde un archivo de texto.
   - Generar de forma aleatoria indicando filas y columnas.
3. Forma de ejecucion:
   - Ejecutar una cantidad fija `N` de generaciones.
   - Correr indefinidamente con un intervalo en milisegundos entre pasos.

Si en una generacion no cambia ninguna celda del tablero, la simulacion se detiene sola.

## Formato de archivos semilla

La primera linea indica la cantidad de filas y columnas separadas por espacio. Las lineas siguientes representan el tablero con un caracter por celda:

- En modo clasico: `O` (o `x`) para Viva, `.` para Muerta.
- En modo extendido: `O` para Viva, `.` para Muerta, `E` para Enferma, `X` (o `L`) para Latente.

### Ejemplos incluidos (`ejemplos/`)

- `ejemplos/oscilador.txt`: patron oscilador de 5x5 (cambia entre vertical y horizontal).
- `ejemplos/planeador.txt`: patron planeador de 8x8 que avanza hasta estabilizarse en una esquina.
- `ejemplos/extendido.txt`: grilla de 6x6 con celdas vivas, muertas, enfermas y latentes (para modo extendido).
- `ejemplos/ejemplo_enunciado.txt`: ejemplo de 4x5 del enunciado usando `x` y `.` (para modo clasico).

## Diseno y clases principales

El proyecto separa la logica del negocio (`modelo`) de la interfaz por consola (`vista`).

### Paquete `modelo`

- `Estado` (clase abstracta): define el contrato de cualquier estado de celda (`estaViva()`, `calcularProximo(int vecinosVivos)` y `simbolo()`). Permite aplicar polimorfismo en `Celda` sin usar condicionales por tipo de estado.
- `Viva` y `Muerta`: implementan las reglas basicas del Juego de la Vida.
- `Celda`: guarda su `Estado` actual y su `proximoEstado`. Delega las reglas al estado y actualiza en dos pasos para que todas las celdas calculen sobre la generacion actual antes de cambiar.
- `Tablero`: contiene la matriz de `Celda`, cuenta los 8 vecinos vivos de cada posicion y coordina los dos pasos de `avanzarGeneracion()`. No imprime por pantalla.
- `FabricaEstados`: centraliza la creacion de los estados base (por simbolo, aleatorio o por transicion).
- `CargadorTablero`: crea un `Tablero` leyendo un archivo de texto o generandolo al azar, validando errores de formato, archivo inexistente o dimensiones invalidas.

### Extension (sin modificar las clases anteriores)

- `Enferma`: extiende `Estado`. Se considera viva (`estaViva()` devuelve `true`) y en la generacion siguiente siempre pasa a `Muerta`.
- `Latente`: extiende `Estado`. Se considera muerta (`estaViva()` devuelve `false`) y si tiene exactamente 1 vecino vivo pasa a `Viva`.
- `VivaEnfermable`: extiende `Viva`. Con un 25% de probabilidad devuelve `Enferma`; si no se enferma delega en `super.calcularProximo(...)`.
- `FabricaEstadosExtendida`: extiende `FabricaEstados` para devolver `VivaEnfermable` en lugar de `Viva` y soportar los nuevos simbolos y generacion aleatoria.

### Paquete `vista` y punto de entrada

- `Consola`: maneja el menu, lectura de datos, validacion de entradas y muestra el tablero por pantalla en cada generacion.
- `Main`: inicia la aplicacion.

## Como agregar nuevos estados o reglas

Para sumar otro estado o cambiar reglas con cambios minimos:

1. Crear una nueva clase que extienda `Estado` (o alguna subclase existente, como `Viva` o `Muerta`) e implementar `estaViva()`, `calcularProximo(int vecinosVivos)` y `simbolo()`.
2. Crear una nueva subclase de `FabricaEstados` (o de `FabricaEstadosExtendida`) que devuelva el nuevo estado en `crearPorSimbolo`, `crearAleatorio` o sobrescribiendo el metodo de creacion que corresponda.
3. Pasar esa fabrica al `CargadorTablero` desde `Consola`, sin necesidad de tocar `Tablero`, `Celda`, `CargadorTablero` ni los estados ya existentes.
