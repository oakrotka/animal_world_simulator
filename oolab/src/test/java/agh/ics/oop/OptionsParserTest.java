package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionsParser;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OptionsParserTest {
    @Test
    void parseOptionsTest() {
        String[] input = {"f", "b", "b", "", "rl", "r", ">:3c", "llllll", "l", "f", "b"};
        List<MoveDirection> output = Arrays.asList(
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT,
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD
        );

        assertEquals(output, OptionsParser.parseOptions(input));
        assertEquals(new ArrayList<>(), OptionsParser.parseOptions(new String[0]));
    }
}
