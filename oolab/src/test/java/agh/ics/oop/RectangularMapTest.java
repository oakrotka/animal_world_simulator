package agh.ics.oop;

import agh.ics.oop.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RectangularMapTest {
    @Test
    void boundsTest() {
        RectangularMap map = new RectangularMap(3, 3);
        Animal msciwoj = new Animal(new Vector2d(2, 2));

        for (int i = 0; i < 2; i++) {
            msciwoj.move(MoveDirection.FORWARD, map);
        }
        msciwoj.move(MoveDirection.RIGHT, map);
        for (int i = 0; i < 2; i++) {
            msciwoj.move(MoveDirection.FORWARD, map);
        }

        assertTrue(msciwoj.isAt(new Vector2d(3, 3)));

        for (int i = 0; i < 4; i++) {
            msciwoj.move(MoveDirection.BACKWARD, map);
        }
        msciwoj.move(MoveDirection.LEFT, map);
        for (int i = 0; i < 4; i++) {
            msciwoj.move(MoveDirection.BACKWARD, map);
        }

        assertTrue(msciwoj.isAt(new Vector2d(0, 0)));
    }

    @Test
    void placeAndGetTest() {
        Animal jacek = new Animal();
        Animal placek = new Animal();
        RectangularMap map = new RectangularMap(5, 5);

        assertTrue(map.place(jacek));
        assertFalse(map.place(placek));

        assertSame(map.objectAt(new Vector2d(2, 2)), jacek);
        assertSame(null, map.objectAt(new Vector2d(0, 0)));
    }

    @Test
    void moveTest() {
        RectangularMap map = new RectangularMap(4, 4);
        Animal olimpia = new Animal(new Vector2d(4, 3));
        Animal aprilia = new Animal(new Vector2d(2, 4));

        map.place(aprilia);
        map.place(olimpia);

        // Try to walk out the map
        map.move(olimpia, MoveDirection.FORWARD);
        map.move(olimpia, MoveDirection.FORWARD);
        map.move(olimpia, MoveDirection.RIGHT);

        map.move(aprilia, MoveDirection.RIGHT);

        // Bump into each other for a while
        for (int i = 0; i < 10; i++) {
            map.move(aprilia, MoveDirection.FORWARD);
            map.move(olimpia, MoveDirection.BACKWARD);
        }

        // And now kiss
        map.move(aprilia, MoveDirection.BACKWARD);
        map.move(olimpia, MoveDirection.BACKWARD);
        map.move(olimpia, MoveDirection.LEFT);
        map.move(olimpia, MoveDirection.LEFT);
        map.move(aprilia, MoveDirection.FORWARD);
        map.move(olimpia, MoveDirection.FORWARD);

        assertTrue(aprilia.isAt(new Vector2d(2, 4)));
        assertTrue(olimpia.isAt(new Vector2d(3, 4)));

        assertEquals(MapDirection.EAST, aprilia.getDirection());
        assertEquals(MapDirection.WEST, olimpia.getDirection());
    }

    @Test
    // Tests the isOccupied method
    void toiletTest() {
        RectangularMap stalls = new RectangularMap(1, 0);
        Animal grzegorz = new Animal(new Vector2d(1, 0));
        stalls.place(grzegorz);

        assertFalse(stalls.isOccupied(new Vector2d(0, 0)));
        assertTrue(stalls.isOccupied(new Vector2d(1, 0)));
    }

    @Test
    void toStringTest() {
        RectangularMap map = new RectangularMap(3, 3);
        for (int i = 0; i < 4; i++) {
            Animal horacy = new Animal(new Vector2d(i, i));
            map.place(horacy);
            for (int j = 0; j < i; j++) {
                map.move(horacy, MoveDirection.RIGHT);
            }
        }

        String expectedOutput = """
                 y\\x  0 1 2 3
                  4: ---------
                  3: | | | |<|
                  2: | | |v| |
                  1: | |>| | |
                  0: |^| | | |
                 -1: ---------
                """;

        assertEquals(expectedOutput, map.toString());
    }
}
