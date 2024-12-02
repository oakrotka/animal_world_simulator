package agh.ics.oop;

import agh.ics.oop.model.entity.Grass;
import agh.ics.oop.model.data.Vector2d;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GrassTest {
    @Test
    void constructorAndLocationTest() {
        Grass przemyslaw = new Grass(new Vector2d(21, 37));
        assertEquals(new Vector2d(21, 37), przemyslaw.getLocation());
        Grass zbigniew = new Grass(new Vector2d(0, 0));
        assertEquals(new Vector2d(0, 0), zbigniew.getLocation());
    }

    @Test
    void toStringTest() {
        Grass robert = new Grass(new Vector2d(3, 4));
        assertEquals("*", robert.toString());
    }
}
