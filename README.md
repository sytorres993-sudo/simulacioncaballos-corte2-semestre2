# Simulación de Carrera de Caballos

Este proyecto es una simulación de una carrera de caballos desarrollada en Java. Utiliza hilos para simular el progreso de cada caballo en la carrera y muestra los resultados de cada ronda, además de guardar los datos en una base de datos ficticia.

## Características

- Simulación de una carrera de caballos con múltiples rondas.
- Uso de hilos para representar el avance de cada caballo.
- Visualización en consola del progreso de la carrera en tiempo real.
- Clasificación de los caballos según su tiempo final.
- Almacenamiento de resultados en una base de datos ficticia.
- Posibilidad de ejecutar múltiples rondas consecutivas.

## Estructura del Código

### Clases principales

- **SimulacionCarrera**: Clase principal que gestiona la simulación de la carrera, incluyendo la inicialización de caballos, ejecución de rondas, y almacenamiento de resultados.
- **Caballo**: Representa a cada caballo en la carrera. Implementa la interfaz `Runnable` para simular su avance en un hilo independiente.
- **BaseDatos**: Clase ficticia que simula el almacenamiento de los resultados de cada ronda.

### Métodos principales

- `ejecutarRonda()`: Ejecuta una ronda de la carrera, mostrando el progreso y los resultados.
- `mostrarProgreso()`: Muestra en tiempo real el avance de cada caballo en la carrera.
- `mostrarResultados()`: Ordena y muestra los resultados de la ronda actual.
- `ejecutarMultiplesRondas(int cantidad)`: Permite ejecutar varias rondas consecutivas.

## Ejecución

1. Asegúrate de tener configurado un entorno de desarrollo Java.
2. Compila y ejecuta la clase `SimulacionCarrera`.
3. Llama al método `ejecutarRonda()` para simular una sola ronda o `ejecutarMultiplesRondas(int cantidad)` para simular varias rondas.

## Ejemplo de Salida

- Progreso de la carrera en tiempo real:
  ```
  ┌─ Progreso de la carrera ─────────────────────┐
  │ Manchas      [███████░░░░░░░░░░░░░░░░░░░░░░]  25%
  │ Copo         [█████████████░░░░░░░░░░░░░░░░]  50%
  │ Capuchino    [███████████████████░░░░░░░░░░]  75%
  └──────────────────────────────────────────────┘
  ```

- Resultados de la ronda:
  ```
  ╔════════════════════════════════════════════╗
  ║           RESULTADOS RONDA  1              ║
  ╚════════════════════════════════════════════╝

   1º lugar: Manchas (Tiempo: 120ms)
   2º lugar: Copo (Tiempo: 150ms)
   3º lugar: Capuchino (Tiempo: 180ms)
  ```

## Requisitos

- Java 8 o superior.

## Notas

- La clase `BaseDatos` es una simulación y no utiliza una base de datos real.
- El progreso de los caballos y los tiempos finales son simulados de forma aleatoria.

## Autor

Proyecto desarrollado como ejemplo de simulación en Java.
