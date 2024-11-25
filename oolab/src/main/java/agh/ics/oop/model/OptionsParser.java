package agh.ics.oop.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OptionsParser {
    public static List<MoveDirection> parseOptions(String[] options) {
        List<MoveDirection> parsedOptions = new ArrayList<>();
        for (String option: options) {
            parsedOptions.add(switch (option) {
                case "f", "forward"  -> MoveDirection.FORWARD;
                case "b", "backward" -> MoveDirection.BACKWARD;
                case "r", "right"    -> MoveDirection.RIGHT;
                case "l", "left"     -> MoveDirection.LEFT;
                default -> throw new IllegalArgumentException(option + " is not legal move specification");
            });
        }
        return parsedOptions;
    }
}
