package agh.ics.oop;

import java.util.ArrayList;
import java.util.List;

public class SimulationEngine {
    protected final List<Simulation> simulations;
    protected final List<Thread> threads;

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

    public void awaitSimulationsEnd() {
        for (Thread thread: threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
