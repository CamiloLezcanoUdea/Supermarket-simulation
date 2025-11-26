/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermarketsimulation;

/**
 *
 * @author Camilo Lezcano
 */
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Customer {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);
    private final int id;
    private final String name;
    private final List<Product> products;

    public Customer(String name, List<Product> products) {
        this.id = COUNTER.getAndIncrement();
        this.name = name;
        this.products = products;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Product> getProducts() { return products; }

    public double totalCost() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    public long totalProcessingTimeMillis() {
        return products.stream().mapToLong(Product::getProcessingTimeMillis).sum();
    }

    @Override
    public String toString() {
        return String.format("Cliente #%d: %s (productos=%d)", id, name, products.size());
    }
}
