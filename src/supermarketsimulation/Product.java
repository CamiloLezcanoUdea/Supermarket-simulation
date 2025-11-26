/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermarketsimulation;

/**
 *
 * @author Camilo Lezcano
 */
public class Product {
    private final String name;
    private final double price;
    private final long processingTimeMillis; // tiempo de procesamiento del producto en ms

    public Product(String name, double price, long processingTimeMillis) {
        this.name = name;
        this.price = price;
        this.processingTimeMillis = processingTimeMillis;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public long getProcessingTimeMillis() { return processingTimeMillis; }

    @Override
    public String toString() {
        return String.format("%s - $%.2f - %d ms", name, price, processingTimeMillis);
    }
}

