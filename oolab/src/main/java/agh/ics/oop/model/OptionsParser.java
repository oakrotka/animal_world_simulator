package agh.ics.oop.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OptionsParser {
    public static List<MoveDirection> parseOptions(String[] options) {
        List<MoveDirection> parsedOptions = new ArrayList<>();
        for (String option: options) {
            MoveDirection res = switch (option) {
                case "f" -> MoveDirection.FORWARD;
                case "b" -> MoveDirection.BACKWARD;
                case "r" -> MoveDirection.RIGHT;
                case "l" -> MoveDirection.LEFT;
                default -> null;
            };
            if (res != null) {
                parsedOptions.add(res);
            }
        }
        return parsedOptions;
    }
}
