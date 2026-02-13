# Ejercicios de Profiling en Java

Este proyecto contiene una colección de pequeños programas en Java diseñados para simular problemas comunes de rendimiento y memoria. Sirve como un sandbox práctico para aprender a usar herramientas de profiling como **JVisualVM**, **JConsole** y **Java Flight Recorder** para diagnosticar y entender estos problemas.

## Cómo Ejecutar

1.  Compila y ejecuta la clase `Main`.
2.  Aparecerá un menú en tu consola.
3.  Ingresa el número correspondiente al ejercicio que deseas ejecutar.
4.  Conecta tu herramienta de profiling preferida al proceso Java en ejecución.

---

## 1. Fuga de Memoria (`MemoryLeakExercise.java`)

### El Problema
Este ejercicio simula una **fuga de memoria** clásica, donde se crean objetos continuamente pero nunca se liberan, provocando que el uso de memoria de la aplicación crezca indefinidamente hasta que finalmente falla con un `OutOfMemoryError`.

### Qué Observar en JVisualVM
*   **Pestaña Monitor:** Observa el gráfico del **Heap**. Verás que aumenta constantemente en un patrón de "escalera". Las pequeñas caídas son el Recolector de Basura (GC) intentando liberar memoria, pero sin éxito porque los objetos todavía están referenciados.
*   **Pestaña Sampler (Memory):** Inicia el muestreador de memoria. Rápidamente verás que los objetos `com.estudio.Person` y `byte[]` están ocupando la gran mayoría de la memoria.
*   **Heap Dump:** Toma un **Volcado de Memoria (Heap Dump)**. Analiza una instancia de la clase `Person`. En la vista de "Referencias", descubrirás que está siendo retenida en memoria por `memoryLeakList`, un `ArrayList` estático que nunca se limpia.

### Conclusión
Este ejercicio demuestra cómo las colecciones estáticas de larga duración pueden convertirse fácilmente en una fuente de fugas de memoria si se les añaden objetos pero nunca se eliminan.

---

## 2. Punto Caliente de CPU (`CpuHotSpotExercise.java`)

### El Problema
Este ejercicio simula un **punto caliente de CPU (CPU hot spot)**, donde un método específico contiene un cálculo muy intensivo que consume todos los recursos de la CPU disponibles, haciendo que la aplicación no responda o sea lenta.

### Qué Observar en JVisualVM
*   **Pestaña Monitor:** El gráfico de **Uso de CPU** se disparará y se mantendrá en o cerca del 100%.
*   **Pestaña Sampler (CPU):** Esta es la herramienta clave. Inicia el muestreador de CPU. Después de unos segundos, mostrará claramente que la mayor parte del tiempo de la aplicación se consume dentro del método `CpuHotSpotExercise.doHeavyWork()`. Este es tu "punto caliente".

### Conclusión
Perfilar el uso de la CPU es fundamental para identificar cuellos de botella en el rendimiento. El muestreador ayuda a señalar los métodos exactos que necesitan optimización.

---

## 3. Bloqueo de Hilos (`DeadlockExercise.java`)

### El Problema
Este ejercicio crea un **deadlock**, una situación en la que dos o más hilos se bloquean para siempre, cada uno esperando un recurso que el otro posee. Esto provoca que partes de tu aplicación se congelen.

### Qué Observar en JVisualVM
*   **Pestaña Threads:** Después de unos momentos, JVisualVM detectará automáticamente el problema y mostrará una advertencia en rojo: **"Deadlock detected"**.
*   **Thread Dump:** Haz clic en el botón **"Thread Dump"**. En el análisis del volcado, JVisualVM te mostrará explícitamente la cadena de bloqueo. Detallará qué hilo está reteniendo qué bloqueo y qué bloqueo está esperando, señalándote las líneas exactas de código que causan la espera circular.

### Conclusión
Los deadlocks pueden ser difíciles de encontrar solo mirando el código. La capacidad de un profiler para inspeccionar los estados de los hilos y detectar automáticamente estas dependencias circulares es invaluable para depurar aplicaciones concurrentes.

---

## 4. Agitación del GC (`GcChurnExercise.java`)

### El Problema
Este ejercicio simula la creación y destrucción excesiva de objetos, un fenómeno conocido como **Agitación del GC (GC Churn)**. Aunque no es una fuga de memoria (la memoria no crece para siempre), obliga al Recolector de Basura a trabajar constantemente, robando ciclos de CPU de tu aplicación y causando potencialmente pausas pequeñas y frecuentes.

### Qué Observar en JVisualVM
*   **Pestaña Monitor:** El gráfico del **Heap** mostrará un patrón de **"dientes de sierra"** muy pronunciado: el uso de memoria se dispara y luego cae verticalmente cuando el GC limpia. El gráfico de **Actividad del GC** mostrará una actividad alta y constante.
*   **Plugin VisualGC:** Esta es la mejor herramienta para este escenario. Verás que el **Espacio Edén** se llena y se vacía a un ritmo extremadamente rápido. También notarás que los espacios **Survivor** y **Old Gen** permanecen casi vacíos, lo que indica que los objetos mueren muy jóvenes.

### Conclusión
Esto demuestra que el rendimiento de una aplicación no solo se trata de fugas de memoria, sino también de *eficiencia* de la memoria. Una alta tasa de asignación (GC Churn) es un signo de código ineficiente, a menudo implicando la creación de objetos dentro de bucles cerrados, que puede ser optimizado para mejorar el rendimiento.
