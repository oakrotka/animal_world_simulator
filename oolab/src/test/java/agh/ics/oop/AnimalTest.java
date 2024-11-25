package agh.ics.oop;

import agh.ics.oop.model.data.MapDirection;
import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.data.Vector2d;
import agh.ics.oop.model.entity.Animal;
import agh.ics.oop.model.util.MoveValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AnimalTest {
    @Test
    void constructorTest() {
        Animal hatsuneMiku = new Animal();

        assertEquals(MapDirection.NORTH, hatsuneMiku.getDirection());
        assertTrue(hatsuneMiku.isAt(new Vector2d(2, 2)));

        Animal ignacy = new Animal(new Vector2d(21, 37));
        assertEquals(MapDirection.NORTH, ignacy.getDirection());
        assertTrue(ignacy.isAt(new Vector2d(21, 37)));
    }

    static class Allower implements MoveValidator {
        @Override
        public boolean canMoveTo(Vector2d position) {
            return true;
        }
    }

    static class Disallower implements MoveValidator {
        @Override
        public boolean canMoveTo(Vector2d position) {
            return false;
        }
    }

    @Test
    void moveTest() {
        Animal ziemowit = new Animal(new Vector2d(2, 2));

        ziemowit.move(MoveDirection.FORWARD, new Disallower());
        assertEquals(MapDirection.NORTH, ziemowit.getDirection());
        assertTrue(ziemowit.isAt(new Vector2d(2, 2)));

        ziemowit.move(MoveDirection.BACKWARD, new Disallower());
        assertEquals(MapDirection.NORTH, ziemowit.getDirection());
        assertTrue(ziemowit.isAt(new Vector2d(2, 2)));

        // I assume turning left or right with Disallower would be UB,
        // so I'm not testing it

        ziemowit.move(MoveDirection.FORWARD, new Allower());
        assertEquals(MapDirection.NORTH, ziemowit.getDirection());
        assertTrue(ziemowit.isAt(new Vector2d(2, 3)));

        ziemowit.move(MoveDirection.RIGHT, new Allower());
        assertEquals(MapDirection.EAST, ziemowit.getDirection());
        assertTrue(ziemowit.isAt(new Vector2d(2, 3)));

        ziemowit.move(MoveDirection.BACKWARD, new Allower());
        assertEquals(MapDirection.EAST, ziemowit.getDirection());
        assertTrue(ziemowit.isAt(new Vector2d(1, 3)));

        ziemowit.move(MoveDirection.LEFT, new Allower());
        assertEquals(MapDirection.NORTH, ziemowit.getDirection());
        assertTrue(ziemowit.isAt(new Vector2d(1, 3)));
    }

    @Test
    void toStringTest() {
        Animal bernard = new Animal();

        assertEquals("^", bernard.toString());

        bernard.move(MoveDirection.RIGHT, new Allower());
        assertEquals(">", bernard.toString());

        bernard.move(MoveDirection.RIGHT, new Allower());
        assertEquals("v", bernard.toString());

        bernard.move(MoveDirection.RIGHT, new Allower());
        assertEquals("<", bernard.toString());
    }

    @Test
    void getterTest() {
        Animal stanislaw = new Animal(new Vector2d(7, 8));
        assertEquals(new Vector2d(7, 8), stanislaw.getLocation());
        assertEquals(MapDirection.NORTH, stanislaw.getDirection());

        // Make sure that we do not always return NORTH as the direction
        stanislaw.move(MoveDirection.RIGHT, new Allower());
        assertEquals(MapDirection.EAST, stanislaw.getDirection());
    }
}
