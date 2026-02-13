package com.visualizer.exercices;

public class CpuHotSpotExercise {

    public static void run() {
        System.out.println("Iniciando Ejercicio 2: Consumo Excesivo de CPU (Hot Spot)");
        System.out.println("Observa en JVisualVM cómo la 'CPU usage' se dispara.");
        System.out.println("Usa el 'Sampler' de CPU para identificar el método 'doHeavyWork'.");
        System.out.println("----------------------------------------------------------");

        new Thread(CpuHotSpotExercise::doHeavyWork, "Worker-1").start();
        new Thread(CpuHotSpotExercise::doHeavyWork, "Worker-2").start();
    }

    private static void doHeavyWork() {
        long counter = 0;
        while (true) {
            // Operación matemática sin sentido solo para quemar CPU
            double result = Math.sqrt(Math.random() * 1_000_000);
            counter++;
            if (counter % 10_000_000 == 0) {
                System.out.println(Thread.currentThread().getName() + " ha realizado " + counter + " operaciones.");
            }
        }
    }
}
