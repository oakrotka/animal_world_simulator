package agh.ics.oop.model.util;

import agh.ics.oop.model.map.WorldMap;

public class ConsoleMapDisplay implements MapChangeListener {
    private int timesObserved = 0;

    @Override
    public void mapChanged(WorldMap worldMap, String message) {
        timesObserved += 1;
        synchronized (System.out) {
            System.out.println("New change to map " + worldMap.getId() + ":");
            System.out.println(message);
            System.out.println(worldMap);
            System.out.println("There have been " + timesObserved + " registered updates to the map so far.\n");
        }
    }

    public int queryTimesObserved() {
        return timesObserved;
    }
}
