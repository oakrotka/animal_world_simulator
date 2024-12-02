package agh.ics.oop.model.entity;

import agh.ics.oop.model.data.Vector2d;

public class Grass implements WorldElement {
    Vector2d location;

    public Grass(Vector2d position) {
        location = position;
    }

    @Override
    public Vector2d getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "*";
    }
}
