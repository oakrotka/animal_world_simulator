package agh.ics.oop.model.entity;

import agh.ics.oop.model.util.MoveValidator;
import agh.ics.oop.model.data.MapDirection;
import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.data.Vector2d;

public class Animal implements WorldElement {
    private MapDirection direction = MapDirection.NORTH;
    private Vector2d location;

    public static final Vector2d UPPER_RIGHT_WORLD_BOUND = new Vector2d(4, 4);
    public static final Vector2d LOWER_LEFT_WORLD_BOUND  = new Vector2d(0, 0);

    public Animal() {
        this.location = new Vector2d(2, 2);
    }

    public Animal(Vector2d position) {
        this.location = position;
    }

    @Override
    public String toString() {
        return switch (this.direction) {
            case NORTH -> "^";
            case EAST -> ">";
            case WEST -> "<";
            case SOUTH -> "v";
        };
    }

    public boolean isAt(Vector2d position) {
        return position.equals(location);
    }

    public Vector2d move(MoveDirection direction, MoveValidator validator) {
        Vector2d toMove = null;
        switch (direction) {
            case FORWARD  -> toMove = this.direction.toUnitVector();
            case BACKWARD -> toMove = this.direction.toUnitVector().opposite();
            case LEFT  -> this.direction = this.direction.previous();
            case RIGHT -> this.direction = this.direction.next();
        }
        if (toMove != null && validator.canMoveTo(location.add(toMove))) {
            location = location.add(toMove);
        }
        return location;
    }

    public MapDirection getDirection() {
        return direction;
    }

    @Override
    public Vector2d getLocation() {
        return location;
    }
}
