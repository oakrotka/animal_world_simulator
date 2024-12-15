package agh.ics.oop;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimulationEngine {
    protected final List<Simulation> simulations;
    protected final List<Thread> threads;
    protected final ExecutorService pool = Executors.newFixedThreadPool(4);

    public SimulationEngine(List<Simulation> simulations) {
        this.simulations = simulations;
        this.threads = new ArrayList<>(simulations.size());
    }

    public void runSync() {
        for (Simulation sim: simulations) {
            sim.run();
        }
    }

    public void runAsync() {
        for (Simulation sim: simulations) {
            Thread thread = new Thread(sim);
            threads.add(thread);
            thread.start();
        }
    }

    public void runAsyncInThreadPool() {
        for (Simulation sim: simulations) {
            pool.submit(sim);
        }
    }

    public void awaitSimulationsEnd() {
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        try {
            pool.shutdown();
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                pool.shutdownNow();
                System.out.println("Warning: Some threads have not finished before being killed off");
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    public void closeSimulationNow() {
        for (Thread thread : threads) {
            thread.interrupt();
        }
        try {
            pool.shutdown();
            if (!pool.awaitTermination(1, TimeUnit.SECONDS)) {
                pool.shutdownNow();
                System.out.println("Warning: Some threads have not finished before being killed off");
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
