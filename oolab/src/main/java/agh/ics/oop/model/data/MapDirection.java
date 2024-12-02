package agh.ics.oop.model.data;

public enum MapDirection {
    NORTH,
    SOUTH,
    EAST,
    WEST;

    @Override
    public String toString() {
        return switch (this) {
            case NORTH -> "Północ";
            case SOUTH -> "Południe";
            case EAST  -> "Wschód";
            case WEST  -> "Zachód";
        };
    }

    public MapDirection next() {
        return switch (this) {
            case NORTH -> EAST;
            case SOUTH -> WEST;
            case EAST  -> SOUTH;
            case WEST  -> NORTH;
        };
    }

    public MapDirection previous() {
        // I wonder if this is optimised?
        return this.next().next().next();
    }

    public Vector2d toUnitVector() {
        return switch (this) {
            case NORTH -> new Vector2d(0, 1);
            case SOUTH -> new Vector2d(0, -1);
            case EAST  -> new Vector2d(1, 0);
            case WEST  -> new Vector2d(-1, 0);
        };
    }
}
