package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionsParser;
import agh.ics.oop.model.Vector2d;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");
        World.run(args);
        System.out.println("Stop");
        Vector2d position1 = new Vector2d(1,2);
        System.out.println(position1);
        Vector2d position2 = new Vector2d(-2,1);
        System.out.println(position2);
        System.out.println(position1.add(position2));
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
