package com.visualizer.exercices;

public class GcChurnExercise {

    public static void run() throws InterruptedException {
        System.out.println("Iniciando Ejercicio 4: Creación Excesiva de Objetos (GC Churn)");
        System.out.println("Observa el patrón de 'diente de sierra' en el 'Heap' de JVisualVM.");
        System.out.println("Revisa la alta 'GC activity' y usa el plugin 'VisualGC'.");
        System.out.println("----------------------------------------------------------");

        while (true) {
            // Creamos 100,000 objetos que se vuelven basura inmediatamente
            for (int i = 0; i < 100000; i++) {
                String temp = new String("Objeto temporal " + i);
            }
            Thread.sleep(50); // Pequeña pausa
        }
    }
}
