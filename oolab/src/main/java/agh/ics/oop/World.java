package agh.ics.oop;

import agh.ics.oop.model.*;

import java.util.List;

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

        Animal hatsuneMiku = new Animal();
        System.out.println(hatsuneMiku);

        List<MoveDirection> directions = OptionsParser.parseOptions(args);
        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));

        Simulation simulation = new Simulation(positions, directions, new RectangularMap(4, 4));
        simulation.run();

        Simulation grassSimulation = new Simulation(positions, directions, new GrassField(10));
        grassSimulation.run();
    }

    private static void run(List<MoveDirection> instructions) {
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
