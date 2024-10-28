package agh.ics.oop.model;

public class Animal {
    private MapDirection direction = MapDirection.NORTH;
    private Vector2d location;

    public Animal() {
        this.location = new Vector2d(2, 2);
    }

    public Animal(Vector2d position) {
        this.location = position;
    }

    @Override
    public String toString() {
        return String.format("(%s, %s)", direction, location);
    }

    public boolean isAt(Vector2d position) {
        return position.equals(location);
    }

    private void clampToBounds() {
        this.location = this.location.upperRight(new Vector2d(0, 0)).lowerLeft(new Vector2d(4, 4));
    }

    public void move(MoveDirection direction) {
        switch (direction) {
            case FORWARD  -> this.location = this.location.add(this.direction.toUnitVector());
            case BACKWARD -> this.location = this.location.subtract(this.direction.toUnitVector());
            case LEFT  -> this.direction = this.direction.previous();
            case RIGHT -> this.direction = this.direction.next();
        }
        if (direction == MoveDirection.FORWARD || direction == MoveDirection.BACKWARD) {
            this.clampToBounds();
        }
    }
}
