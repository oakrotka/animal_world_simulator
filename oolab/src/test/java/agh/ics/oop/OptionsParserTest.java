package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionsParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class OptionsParserTest {
    @Test
    void parseOptionsTest() {
        String[] input = {"f", "b", "b", "", "rl", "r", ">:3c", "llllll", "l", "f", "b"};
        MoveDirection[] output = {
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT,
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD
        };

        assertArrayEquals(output, OptionsParser.parseOptions(input));
        assertArrayEquals(new MoveDirection[0], OptionsParser.parseOptions(new String[0]));
    }
}
