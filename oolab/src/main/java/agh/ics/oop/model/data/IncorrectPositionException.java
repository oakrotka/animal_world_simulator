package agh.ics.oop.model.data;

public class IncorrectPositionException extends Exception {
    public IncorrectPositionException(Vector2d v) {
        super("Position " + v + " is not correct.");
    }
}
