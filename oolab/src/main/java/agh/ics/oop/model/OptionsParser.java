package agh.ics.oop.model;

import java.util.Arrays;

public class OptionsParser {
    public static MoveDirection[] parseOptions(String[] options) {
        MoveDirection[] output = new MoveDirection[options.length];
        int i = 0;
        for (String option: options) {
            output[i] = switch (option) {
                case "f" -> MoveDirection.FORWARD;
                case "b" -> MoveDirection.BACKWARD;
                case "r" -> MoveDirection.RIGHT;
                case "l" -> MoveDirection.LEFT;
                default -> null;
            };
            if (output[i] != null) {
                i++;
            }
        }
        return Arrays.copyOfRange(output, 0, i);
    }
}
