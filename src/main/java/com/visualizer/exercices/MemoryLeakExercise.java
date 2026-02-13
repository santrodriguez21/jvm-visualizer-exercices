package com.visualizer.exercices;

import com.visualizer.domain.Person;

import java.util.ArrayList;
import java.util.List;

public class MemoryLeakExercise {

    private static final List<Person> memoryLeakList = new ArrayList<>();

    public static void run() throws InterruptedException {
        System.out.println("Iniciando Ejercicio 1: Fuga de Memoria (Memory Leak)");
        System.out.println("Observa en JVisualVM cómo el 'Heap' crece sin parar.");
        System.out.println("Usa el 'Heap Dump' para encontrar la referencia a 'memoryLeakList'.");
        System.out.println("----------------------------------------------------------");

        int iteration = 0;
        while (true) {
            for (int i = 0; i < 10000; i++) {
                memoryLeakList.add(new Person("Persona-" + i, iteration));
            }

            iteration++;
            System.out.println("Iteración " + iteration + " completada. Total de objetos: " + memoryLeakList.size());
            Thread.sleep(2000);
        }
    }
}
