package agh.ics.oop;

import agh.ics.oop.model.data.MapDirection;
import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.data.Vector2d;
import agh.ics.oop.model.entity.Animal;
import agh.ics.oop.model.map.AbstractWorldMap;
import agh.ics.oop.model.map.GrassField;
import agh.ics.oop.model.map.RectangularMap;
import agh.ics.oop.model.map.WorldMap;
import agh.ics.oop.model.util.ConsoleMapDisplay;
import agh.ics.oop.model.util.OptionsParser;
import agh.ics.oop.model.util.RandomPositionGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World {
    public static void main(String[] args) {
        try {
            World.run(OptionsParser.parseOptions(args));
        } catch (IllegalArgumentException e) {
            System.out.println("Exception when running World: " + e);
            return;
        }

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

        List<MoveDirection> directions;
        try {
            directions = OptionsParser.parseOptions(args);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception when parsing directions: " + e);
            return;
        }
        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));

        RectangularMap map = new RectangularMap(5, 5);
        map.registerChangeObserver(new ConsoleMapDisplay());
        Simulation simulation = new Simulation(positions, directions, map);
//        simulation.run();

        GrassField field = new GrassField(10);
        field.registerChangeObserver(new ConsoleMapDisplay());
        Simulation grassSimulation = new Simulation(positions, directions, field);
//        grassSimulation.run();

//        SimulationEngine engine = new SimulationEngine(List.of(simulation, grassSimulation));
//        engine.runAsync();
//        engine.awaitSimulationsEnd();

        Random rng = new Random();
        int knownWorlds = 1000;
        List<Simulation> multiverse = new ArrayList<>(knownWorlds);
        for (int i = 0; i < knownWorlds; i++) {
            AbstractWorldMap universeMap = (rng.nextBoolean()) ? new RectangularMap(10, 10) : new GrassField(10);
            universeMap.registerChangeObserver(new ConsoleMapDisplay());

            List<Vector2d> universePositions = new ArrayList<>();
            new RandomPositionGenerator(10, 10, 1 + rng.nextInt(10)).forEach(universePositions::add);

            List<MoveDirection> universeDirections = new ArrayList<>(10);
            for (int j = 0; j < 10; j++) {
                universeDirections.add(
                        switch (rng.nextInt(4)) {
                            case 0 -> MoveDirection.FORWARD;
                            case 1 -> MoveDirection.LEFT;
                            case 2 -> MoveDirection.BACKWARD;
                            default -> MoveDirection.RIGHT;
                        }
                );
            }
            multiverse.add(new Simulation(universePositions, universeDirections, universeMap));
        }
        SimulationEngine multiverseEngine = new SimulationEngine(multiverse);
        multiverseEngine.runAsyncInThreadPool();
        multiverseEngine.awaitSimulationsEnd();

        System.out.println("System zakończył działanie.");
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
