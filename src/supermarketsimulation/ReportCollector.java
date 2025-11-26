/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermarketsimulation;

/**
 *
 * @author Camilo Lezcano
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReportCollector {
    private final List<String> logs = Collections.synchronizedList(new ArrayList<>());
    private double totalRecaudado = 0.0;
    private long totalSimulatedMillis = 0; // suma de tiempos de producto (no wall clock)
    private double totalRealMillis = 0.0; // suma de tiempos reales medidos de clientes

    public synchronized void addRecord(int cashierId, Customer c, long sumProductTimes, double elapsedMillis, String detail) {
        logs.add(detail);
        totalRecaudado += c.totalCost();
        totalSimulatedMillis += sumProductTimes;
        totalRealMillis += elapsedMillis;
    }

    public List<String> getLogs() { return logs; }
    public double getTotalRecaudado() { return totalRecaudado; }
    public long getTotalSimulatedMillis() { return totalSimulatedMillis; }
    public double getTotalRealMillis() { return totalRealMillis; }
}

