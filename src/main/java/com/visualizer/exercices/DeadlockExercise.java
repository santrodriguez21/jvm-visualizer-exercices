package com.visualizer.exercices;

public class DeadlockExercise {

    private static final Object resource1 = new Object();
    private static final Object resource2 = new Object();

    public static void run() {
        System.out.println("Iniciando Ejercicio 3: Bloqueo de Hilos (Deadlock)");
        System.out.println("Espera a que JVisualVM detecte el Deadlock en la pestaña 'Threads'.");
        System.out.println("Usa el 'Thread Dump' para analizar la causa del bloqueo.");
        System.out.println("----------------------------------------------------------");

        new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Hilo 1: Bloqueó el recurso 1");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                System.out.println("Hilo 1: Intentando bloquear el recurso 2...");
                synchronized (resource2) {
                    System.out.println("Hilo 1: Bloqueó el recurso 2 (nunca llegará aquí)");
                }
            }
        }, "Deadlock-Thread-1").start();

        new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Hilo 2: Bloqueó el recurso 2");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                System.out.println("Hilo 2: Intentando bloquear el recurso 1...");
                synchronized (resource1) {
                    System.out.println("Hilo 2: Bloqueó el recurso 1 (nunca llegará aquí)");
                }
            }
        }, "Deadlock-Thread-2").start();
    }
}
