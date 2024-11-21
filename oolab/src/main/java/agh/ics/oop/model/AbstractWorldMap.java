package agh.ics.oop.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public abstract class AbstractWorldMap implements WorldMap {
    protected Map<Vector2d, Animal> animals = new HashMap<>();

    public Collection<Animal> getAnimals() {
        return animals.values();
    }

    public Collection<WorldElement> getElements() {
        return new ArrayList<>(getAnimals());
    }

    public boolean place(Animal animal) {
        Vector2d location = animal.getLocation();

        if (!canMoveTo(location)) {
            return false;
        }

        animals.put(location, animal);
        return true;
    }

    public void move(Animal animal, MoveDirection direction) {
        Vector2d previousLocation = animal.getLocation();
        Vector2d newLocation = animal.move(direction, this);
        if (!newLocation.equals(previousLocation)) {
            animals.put(newLocation, animals.remove(previousLocation));
        }
    }

    public boolean canMoveTo(Vector2d position) {
        return !animals.containsKey(position);
    }

    public WorldElement objectAt(Vector2d position) {
        return animals.get(position);
    }

    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position);
    }
}
