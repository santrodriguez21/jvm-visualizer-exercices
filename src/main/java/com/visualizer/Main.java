package com.visualizer;

import com.visualizer.exercices.CpuHotSpotExercise;
import com.visualizer.exercices.DeadlockExercise;
import com.visualizer.exercices.GcChurnExercise;
import com.visualizer.exercices.MemoryLeakExercise;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Menú de Ejercicios de Profiling ---");
            System.out.println("Elige un escenario para ejecutar:");
            System.out.println("1. Fuga de Memoria (Memory Leak)");
            System.out.println("2. Consumo Excesivo de CPU (Hot Spot)");
            System.out.println("3. Bloqueo de Hilos (Deadlock)");
            System.out.println("4. Creación Excesiva de Objetos (GC Churn)");
            System.out.println("0. Salir");
            System.out.print("Ingresa tu elección: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                continue;
            }

            switch (choice) {
                case 1:
                    MemoryLeakExercise.run();
                    break;
                case 2:
                    CpuHotSpotExercise.run();
                    break;
                case 3:
                    DeadlockExercise.run();
                    break;
                case 4:
                    GcChurnExercise.run();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        }
    }
}
