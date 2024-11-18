package agh.ics.oop.model;

import agh.ics.oop.model.util.MapVisualizer;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import static java.lang.Math.sqrt;

public class GrassField implements WorldMap {
    private final HashMap<Vector2d, Grass> grassMap = new HashMap<>();
    private final HashMap<Vector2d, Animal> animalMap = new HashMap<>();

    public GrassField(int n) {
        int grassBound = (int) sqrt(10 * n) + 1;
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            Grass grassToPlant;
            Vector2d grassPosition;
            do {
                grassPosition = new Vector2d(r.nextInt(grassBound), r.nextInt(grassBound));
                grassToPlant = new Grass(grassPosition);
            } while (grassMap.putIfAbsent(grassPosition, grassToPlant) != null);
        }
    }

    public Collection<Grass> getGrass() {
        return grassMap.values();
    }

    public Collection<Animal> getAnimals() {
        return animalMap.values();
    }

    @Override
    public boolean place(Animal animal) {
        Vector2d location = animal.getLocation();

        if (!canMoveTo(location)) {
            return false;
        }

        animalMap.put(location, animal);
        return true;
    }

    @Override
    public void move(Animal animal, MoveDirection direction) {
        Vector2d previousLocation = animal.getLocation();
        Vector2d newLocation = animal.move(direction, this);
        if (!newLocation.equals(previousLocation)) {
            animalMap.put(newLocation, animalMap.remove(previousLocation));
        }
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return animalMap.containsKey(position) || grassMap.containsKey(position);
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        WorldElement located = animalMap.get(position);
        if (located == null) {
            located = grassMap.get(position);
        }
        return located;
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        return !animalMap.containsKey(position);
    }

    @Override
    public String toString() {
        MapVisualizer vis = new MapVisualizer(this);

        Vector2d lowerLeft = grassMap.keySet().iterator().next();
        Vector2d upperRight = grassMap.keySet().iterator().next();
        for (Vector2d p: grassMap.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(p);
            upperRight = upperRight.upperRight(p);
        }
        for (Vector2d p: animalMap.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(p);
            upperRight = upperRight.upperRight(p);
        }

        return vis.draw(lowerLeft, upperRight);
    }
}
