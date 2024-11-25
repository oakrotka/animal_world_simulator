package agh.ics.oop.model.util;

import agh.ics.oop.model.map.WorldMap;

public class ConsoleMapDisplay implements MapChangeListener {
    private int timesObserved = 0;

    @Override
    public void mapChanged(WorldMap worldMap, String message) {
        System.out.println("New map change:");
        System.out.println(message);
        System.out.println(worldMap);
        timesObserved += 1;
        System.out.println("There have been " + timesObserved + " registered updates to the map so far.");
    }

    public int queryTimesObserved() {
        return timesObserved;
    }
}
