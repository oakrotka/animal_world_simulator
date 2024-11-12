package agh.ics.oop.model;

import agh.ics.oop.model.util.MapVisualizer;

import java.util.HashMap;
import java.util.Map;

public class RectangularMap implements WorldMap {
    private final Map<Vector2d, Animal> animals = new HashMap<>();
    private final int width;
    private final int height;

    public RectangularMap(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        int x = position.getX();
        int y = position.getY();
        return 0 <= x && x <= width && 0 <= y && y <= height && !isOccupied(position);
    }

    @Override
    public boolean place(Animal animal) {
        Vector2d location = animal.getLocation();

        if (!canMoveTo(location)) {
            return false;
        }

        animals.put(location, animal);
        return true;
    }

    @Override
    public void move(Animal animal, MoveDirection direction) {
        Vector2d previousLocation = animal.getLocation();
        Vector2d newLocation = animal.move(direction, this);
        if (!newLocation.equals(previousLocation)) {
            animals.put(newLocation, animals.remove(previousLocation));
        }
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position);
    }

    @Override
    public Animal objectAt(Vector2d position) {
        return animals.get(position);
    }

    @Override
    public String toString() {
        MapVisualizer visualizer = new MapVisualizer(this);
        return visualizer.draw(new Vector2d(0, 0), new Vector2d(width, height));
    }
}
