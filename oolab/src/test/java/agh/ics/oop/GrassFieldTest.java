package agh.ics.oop;

import agh.ics.oop.model.Grass;
import agh.ics.oop.model.GrassField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GrassFieldTest {
    @Test
    void constructorTest() {
        GrassField desert = new GrassField(0);
        assertEquals(0, desert.getGrass().size());
        assertEquals(0, desert.getAnimals().size());

        GrassField valley = new GrassField(10);
        assertEquals(10, valley.getGrass().size());
        boolean[][] occupiedFields = new boolean[11][11];
        for (Grass grass: valley.getGrass()) {
            int x = grass.getLocation().getX();
            int y = grass.getLocation().getY();
            assertFalse(occupiedFields[x][y]);
            occupiedFields[x][y] = true;
        }
        assertEquals(0, valley.getAnimals().size());
    }

    // TODO
}
