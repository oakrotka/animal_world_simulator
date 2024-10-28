package agh.ics.oop;

import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionsParser;
import agh.ics.oop.model.Vector2d;

public class World {
    public static void main(String[] args) {
        World.run(OptionsParser.parseOptions(args));

        Vector2d position1 = new Vector2d(1,2);
        System.out.println(position1);
        Vector2d position2 = new Vector2d(-2,1);
        System.out.println(position2);
        System.out.println(position1.add(position2));

        System.out.println(MapDirection.NORTH.next());
        System.out.println(MapDirection.NORTH.previous());
        System.out.println(MapDirection.NORTH.toUnitVector());
    }

    private static void run(MoveDirection[] instructions) {
        System.out.println("Start");
        for (MoveDirection instruction: instructions) {
            switch (instruction) {
                case MoveDirection.FORWARD  -> System.out.println("Zwierzak idzie do przodu");
                case MoveDirection.BACKWARD -> System.out.println("Zwierzak idzie do tyłu");
                case MoveDirection.RIGHT    -> System.out.println("Zwierzak skręca w prawo");
                case MoveDirection.LEFT     -> System.out.println("Zwierzak skręca w lewo");
            }
        }
        System.out.println("Stop");
    }
}
