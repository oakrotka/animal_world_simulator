package agh.ics.oop;

import agh.ics.oop.model.data.Vector2d;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Vector2dTest {
    @Test
    void equalsTest() {
        Vector2d v1 = new Vector2d(1,2);
        Vector2d v2 = new Vector2d(1,2);

        Vector2d v1ButEvil = new Vector2d(2,1);

        // You could technically use assertEquals here (as IntelliJ suggests),
        // but I chose to use this form for more verbosity and more appropriate error messages
        assertTrue(v1.equals(v1));
        assertTrue(v1.equals(v2));

        assertEquals(v1.hashCode(), v1.hashCode());
        assertEquals(v1.hashCode(), v2.hashCode());

        assertFalse(v1.equals(new Object()));
        assertFalse(v1.equals(v1ButEvil));
        assertFalse(v1ButEvil.equals(v1));
    }

    @Test
    void toStringTest() {
        Vector2d v = new Vector2d(2137, -3);
        assertEquals("(2137, -3)", v.toString());
    }

    @Test
    void precedesTest() {
        Vector2d v1 = new Vector2d(2, 2);
        Vector2d v2 = new Vector2d(1, 1);
        Vector2d v3 = new Vector2d(1, 3);
        Vector2d v4 = new Vector2d(3, 1);

        assertTrue(v2.precedes(v1));
        assertTrue(v1.precedes(v1));

        assertFalse(v1.precedes(v2));

        assertFalse(v3.precedes(v1));
        assertFalse(v1.precedes(v3));
        assertFalse(v4.precedes(v1));
        assertFalse(v1.precedes(v4));
    }

    @Test
    void followsTest() {
        Vector2d v1 = new Vector2d(2, 2);
        Vector2d v2 = new Vector2d(1, 1);
        Vector2d v3 = new Vector2d(1, 3);
        Vector2d v4 = new Vector2d(3, 1);

        assertTrue(v1.follows(v2));
        assertTrue(v1.follows(v1));

        assertFalse(v2.follows(v1));

        assertFalse(v3.follows(v1));
        assertFalse(v1.follows(v3));
        assertFalse(v4.follows(v1));
        assertFalse(v1.follows(v4));
    }

    @Test
    void upperRightTest() {
        Vector2d v = new Vector2d(1, 3);

        Vector2d v1 = new Vector2d(2, 1);
        // I wonder if it would be cleaner to make the expected value a separate variable?
        assertEquals(new Vector2d(2, 3), v.upperRight(v1));
        assertEquals(new Vector2d(2, 3), v1.upperRight(v));

        Vector2d v2 = new Vector2d(0, 5);
        assertEquals(new Vector2d(1, 5), v.upperRight(v2));

        Vector2d v3 = new Vector2d(5, 1);
        assertEquals(new Vector2d(5, 3), v.upperRight(v3));

        Vector2d v4 = new Vector2d(4, 4);
        assertEquals(v4, v4.upperRight(v));
        assertEquals(v4, v.upperRight(v4));

        Vector2d v5 = new Vector2d(-1, -1);
        assertEquals(v, v5.upperRight(v));
        assertEquals(v, v.upperRight(v5));
    }

    @Test
    void lowerLeftTest() {
        Vector2d v = new Vector2d(1, 3);

        Vector2d v1 = new Vector2d(2, 1);
        assertEquals(new Vector2d(1, 1), v.lowerLeft(v1));
        assertEquals(new Vector2d(1, 1), v1.lowerLeft(v));

        Vector2d v2 = new Vector2d(0, 5);
        assertEquals(new Vector2d(0, 3), v.lowerLeft(v2));

        Vector2d v3 = new Vector2d(3, 0);
        assertEquals(new Vector2d(1, 0), v.lowerLeft(v3));

        Vector2d v4 = new Vector2d(4, 4);
        assertEquals(v, v4.lowerLeft(v));
        assertEquals(v, v.lowerLeft(v4));

        Vector2d v5 = new Vector2d(-1, -1);
        assertEquals(v5, v.lowerLeft(v5));
        assertEquals(v5, v5.lowerLeft(v));
    }

    @Test
    void addTest() {
        Vector2d v1 = new Vector2d(-1, 4);
        Vector2d v2 = new Vector2d(3, 6);

        Vector2d expected = new Vector2d(2, 10);

        assertEquals(expected, v1.add(v2));
        assertEquals(expected, v2.add(v1));
    }

    @Test
    void subtractTest() {
        Vector2d v1 = new Vector2d(-1, 4);
        Vector2d v2 = new Vector2d(3, 6);

        assertEquals(new Vector2d(-4, -2), v1.subtract(v2));
        assertEquals(new Vector2d(4,  2), v2.subtract(v1));
    }

    @Test
    void oppositeTest() {
        Vector2d v = new Vector2d(21, -37);
        assertEquals(new Vector2d(-21, 37), v.opposite());
    }
}
