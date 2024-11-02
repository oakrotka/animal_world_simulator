package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.Vector2d;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AnimalTest {
    @Test
    void defaultConstructorTest() {
        Animal hatsuneMiku = new Animal();

        assertEquals(MapDirection.NORTH, hatsuneMiku.getDirection());
        assertTrue(hatsuneMiku.isAt(new Vector2d(2, 2)));
    }
}
