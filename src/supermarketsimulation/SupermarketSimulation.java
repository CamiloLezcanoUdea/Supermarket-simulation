/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package supermarketsimulation;

/**
 *
 * @author Camilo Lezcano
 */
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class SupermarketSimulation {
    public static void main(String[] args) throws InterruptedException {
        // Configuración: número de cajeras y lista de clientes (puedes modificar)
        int numberOfCashiers = 3;
        BlockingQueue<Customer> queue = new LinkedBlockingQueue<>();
        ReportCollector report = new ReportCollector();

        // Datos de ejemplo: productos y clientes
        Product p1 = new Product("Pan", 1.50, 200);
        Product p2 = new Product("Leche", 2.00, 300);
        Product p3 = new Product("Huevos", 3.20, 250);
        Product p4 = new Product("Arroz", 4.00, 150);
        Product p5 = new Product("Jugo", 2.50, 100);
        Product p6 = new Product("Carne", 12.00, 500);

        Customer c1 = new Customer("Ana", Arrays.asList(p1, p2, p3));
        Customer c2 = new Customer("Carlos", Arrays.asList(p4, p5));
        Customer c3 = new Customer("María", Arrays.asList(p6, p2, p1));
        Customer c4 = new Customer("Pedro", Arrays.asList(p1, p1, p5, p4));
        Customer c5 = new Customer("Laura", Arrays.asList(p3, p3, p2));
        List<Customer> customers = Arrays.asList(c1, c2, c3, c4, c5);

        // Lanzar hilos de cajeras
        ExecutorService cashiersPool = Executors.newFixedThreadPool(numberOfCashiers);
        for (int i = 0; i < numberOfCashiers; i++) {
            cashiersPool.execute(new Cashier(queue, report));
        }

        // Encolar clientes
        for (Customer c : customers) {
            queue.put(c);
        }

        // Encolar "poison pills" para terminar los hilos limpiamente
        // Un "POISON" permitirá a cada cajera terminar cuando lo lea
        Customer poison = new Customer("POISON", Arrays.asList()); 
        queue.put(poison);

        // Medir tiempo real desde aquí hasta que terminen las cajeras
        long wallStart = System.nanoTime();

        // Esperar a que los hilos terminen: shut down y await termination
        cashiersPool.shutdown();
        // Esto permite que los cajeros sigan trabajando hasta que encuentren la poison y terminen
        if (!cashiersPool.awaitTermination(60, TimeUnit.SECONDS)) {
            cashiersPool.shutdownNow();
        }

        long wallEnd = System.nanoTime();
        double wallMillis = (wallEnd - wallStart) / 1_000_000.0;

        // Imprimir reporte
        System.out.println("=== DETALLE DE PROCESOS ===");
        for (String log : report.getLogs()) {
            System.out.println(log);
        }

        System.out.println("=== RESUMEN ===");
        System.out.printf("Total recaudado: $%.2f%n", report.getTotalRecaudado());
        System.out.printf("Suma tiempos simulados (ms): %d ms%n", report.getTotalSimulatedMillis());
        System.out.printf("Suma tiempos medidos por cliente (ms): %.2f ms%n", report.getTotalRealMillis());
        System.out.printf("Tiempo real total (wall-clock) desde encolado hasta fin: %.2f ms%n", wallMillis);
    }
}
