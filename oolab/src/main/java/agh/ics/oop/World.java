package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionsParser;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");
        World.run(args);
        System.out.println("Stop");
    }

    private static void run(String[] args) {
        MoveDirection[] instructions = OptionsParser.parseOptions(args);
        for (MoveDirection instruction: instructions) {
            switch (instruction) {
                case MoveDirection.FORWARD  -> System.out.println("Zwierzak idzie do przodu");
                case MoveDirection.BACKWARD -> System.out.println("Zwierzak idzie do tyłu");
                case MoveDirection.RIGHT    -> System.out.println("Zwierzak skręca w prawo");
                case MoveDirection.LEFT     -> System.out.println("Zwierzak skręca w lewo");
            }
        }
    }
}
