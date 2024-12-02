package agh.ics.oop;

import agh.ics.oop.model.data.*;
import agh.ics.oop.model.entity.Animal;
import agh.ics.oop.model.entity.Grass;
import agh.ics.oop.model.map.GrassField;
import agh.ics.oop.model.util.ConsoleMapDisplay;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class GrassFieldTest {
    @Test
    void constructorTest() {
        GrassField desert = new GrassField(0);
        assertEquals(0, desert.getGrass().size());
        assertEquals(0, desert.getAnimals().size());
        assertEquals(0, desert.getElements().size());

        GrassField valley = new GrassField(10);
        assertEquals(10, valley.getGrass().size());
        boolean[][] occupiedFields = new boolean[11][11];
        for (Grass grass: valley.getGrass()) {
            int x = grass.getLocation().getX();
            int y = grass.getLocation().getY();
            assertTrue(0 <= x && x <= 10);
            assertTrue(0 <= y && y <= 10);
            assertFalse(occupiedFields[x][y]);
            occupiedFields[x][y] = true;
        }
        assertEquals(0, valley.getAnimals().size());
        assertEquals(10, valley.getElements().size());
    }

    @Test
    // Tests placing, objectAt, isOccupied and getElements
    void placeAndGetTest() {
        GrassField area = new GrassField(10);
        Vector2d grassPos = area.getGrass().iterator().next().getLocation();
        assertInstanceOf(Grass.class, area.objectAt(grassPos));
        assertTrue(area.isOccupied(grassPos));
        assertEquals(10, area.getElements().size());

        Animal heniu = new Animal(grassPos);
        // In other tests, this is done implicitly through the `throws` clause in the test's signature
        assertDoesNotThrow(() -> area.place(heniu));
        assertSame(heniu, area.objectAt(grassPos));
        assertTrue(area.isOccupied(grassPos));
        assertEquals(11, area.getElements().size());

        Animal albert = new Animal(new Vector2d(100, 100));
        assertDoesNotThrow(() -> area.place(albert));
        assertSame(albert, area.objectAt(new Vector2d(100, 100)));
        assertThrows(IncorrectPositionException.class, () -> area.place(new Animal(new Vector2d(100, 100))));
        assertTrue(area.isOccupied(new Vector2d(100, 100)));
        assertEquals(12, area.getElements().size());

        assertFalse(area.isOccupied(new Vector2d(-1, -1)));
    }

    @Test
    void moveTest() throws IncorrectPositionException {
        GrassField woods = new GrassField(10);
        Vector2d grassPos = woods.getGrass().iterator().next().getLocation();
        assertInstanceOf(Grass.class, woods.objectAt(grassPos));
        Animal katarzyna = new Animal(grassPos.subtract(new Vector2d(0, 1)));
        // Its woods time for you
        woods.place(katarzyna);
        assertSame(katarzyna, woods.objectAt(grassPos.subtract(new Vector2d(0, 1))));
        woods.move(katarzyna, MoveDirection.FORWARD);
        assertSame(katarzyna, woods.objectAt(grassPos));

        // Copied from RectangularMapTest
        GrassField map = new GrassField(0);
        Animal olimpia = new Animal(new Vector2d(4, 3));
        Animal aprilia = new Animal(new Vector2d(2, 4));

        map.place(aprilia);
        map.place(olimpia);

        map.move(olimpia, MoveDirection.FORWARD);
        // We do not make Olimpia walk out the map here
        map.move(olimpia, MoveDirection.RIGHT);

        map.move(aprilia, MoveDirection.RIGHT);

        for (int i = 0; i < 10; i++) {
            map.move(aprilia, MoveDirection.FORWARD);
            map.move(olimpia, MoveDirection.BACKWARD);
        }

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
    void observerTest() throws IncorrectPositionException {
        GrassField map = new GrassField(10);

        ConsoleMapDisplay queriedTwice = new ConsoleMapDisplay();
        ConsoleMapDisplay getsDeregistered = new ConsoleMapDisplay();
        ConsoleMapDisplay getsAddedLater = new ConsoleMapDisplay();

        map.registerChangeObserver(queriedTwice);
        map.registerChangeObserver(getsDeregistered);

        Animal basia = new Animal(new Vector2d(2, 2));
        map.place(basia);

        map.deregisterChangeObserver(getsDeregistered);
        map.registerChangeObserver(getsAddedLater);

        map.move(basia, MoveDirection.FORWARD);

        assertEquals(2, queriedTwice.queryTimesObserved());
        assertEquals(1, getsDeregistered.queryTimesObserved());
        assertEquals(1, getsAddedLater.queryTimesObserved());
        assertThrows(NoSuchElementException.class, () -> map.deregisterChangeObserver(new ConsoleMapDisplay()));
    }

    @Test
    void boundaryTest() throws IncorrectPositionException {
        GrassField field = new GrassField(10);
        field.place(new Animal(new Vector2d(-1, -1)));
        field.place(new Animal(new Vector2d(12, 12)));
        assertEquals(new Boundary(new Vector2d(-1, -1), new Vector2d(12, 12)), field.getCurrentBounds());
    }
}
