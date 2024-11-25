package agh.ics.oop.model.map;

import agh.ics.oop.model.data.Boundary;
import agh.ics.oop.model.data.Vector2d;

public class RectangularMap extends AbstractWorldMap {
    private final int width;
    private final int height;

    public RectangularMap(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public Boundary getCurrentBounds() {
        return new Boundary(new Vector2d(0, 0), new Vector2d(width, height));
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        int x = position.getX();
        int y = position.getY();
        return super.canMoveTo(position)
                && position.precedes(new Vector2d(width, height))
                && position.follows(new Vector2d(0, 0));
    }
}
