/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermarketsimulation;

/**
 *
 * @author Camilo Lezcano
 */
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Cashier implements Runnable {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);
    private final int id;
    private final BlockingQueue<Customer> queue;
    private final ReportCollector reportCollector; // objeto para recopilar resultados

    public Cashier(BlockingQueue<Customer> queue, ReportCollector reportCollector) {
        this.id = COUNTER.getAndIncrement();
        this.queue = queue;
        this.reportCollector = reportCollector;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Customer customer = queue.take(); // toma siguiente cliente (bloqueante)
                // special poison pill: if customer has name "POISON" -> stop thread
                if (customer.getName().equals("POISON")) {
                    // re-enqueue poison so other cashiers stop too
                    queue.put(customer);
                    break;
                }
                processCustomer(customer);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void processCustomer(Customer c) {
        long customerStart = System.nanoTime();
        StringBuilder detail = new StringBuilder();
        detail.append(String.format("Cajera #%d atiende %s (id=%d)\n", id, c.getName(), c.getId()));
        long sumProductTimes = 0;
        for (Product p : c.getProducts()) {
            detail.append(String.format("  Producto: %s, Precio: $%.2f, Tiempo: %d ms\n",
                    p.getName(), p.getPrice(), p.getProcessingTimeMillis()));
            try {
                Thread.sleep(p.getProcessingTimeMillis()); // simula el tiempo de escanear
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            sumProductTimes += p.getProcessingTimeMillis();
        }
        long customerEnd = System.nanoTime();
        double elapsedMillis = (customerEnd - customerStart) / 1_000_000.0;
        detail.append(String.format("  Tiempo acumulado productos (suma declarada): %d ms\n", sumProductTimes));
        detail.append(String.format("  Tiempo real de cobro por cliente: %.2f ms\n", elapsedMillis));
        detail.append(String.format("  Costo total del cliente: $%.2f\n\n", c.totalCost()));

        // registrar el resultado centralmente
        reportCollector.addRecord(id, c, sumProductTimes, elapsedMillis, detail.toString());
    }
}

