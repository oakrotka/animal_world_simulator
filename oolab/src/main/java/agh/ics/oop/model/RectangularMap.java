package agh.ics.oop.model;

import java.util.HashMap;
import java.util.Map;

public class RectangularMap implements WorldMap {
    private Map<Vector2d, Animal> animals = new HashMap<>();
    private final int width;
    private final int height;

    public RectangularMap(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        return position.getX() <= width && position.getY() <= height;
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
        animal.move(direction, this);
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position);
    }
}
