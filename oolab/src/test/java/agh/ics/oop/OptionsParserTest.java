package agh.ics.oop;

import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.util.OptionsParser;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OptionsParserTest {
    @Test
    void parseOptionsTest() {
        String[] badInput = {"f", "b", "b", "", "rl", "r", ">:3c", "llllll", "l", "f", "b"};
        String[] goodInput = {"f", "b", "backward", "r", "l", "right", "left", "forward", "b"};
        List<MoveDirection> output = Arrays.asList(
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT,
                MoveDirection.RIGHT,
                MoveDirection.LEFT,
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD
        );

        assertThrows(IllegalArgumentException.class, () -> OptionsParser.parseOptions(badInput));
        assertEquals(output, OptionsParser.parseOptions(goodInput));
        assertEquals(new ArrayList<>(), OptionsParser.parseOptions(new String[0]));
    }
}
