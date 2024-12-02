package agh.ics.oop.model.util;

import agh.ics.oop.model.data.MoveDirection;

import java.util.ArrayList;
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
