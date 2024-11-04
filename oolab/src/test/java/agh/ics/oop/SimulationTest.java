package agh.ics.oop;

import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionsParser;
import agh.ics.oop.model.Vector2d;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimulationTest {
    @Test
    // Tests whether the animals have the correct directions and locations after a simulation,
    // as well as whether the input strings are handled correctly
    void runTest() {
        String[] input = {"f", "b", "r", "l", "f", "f", "r", "r", "f", "f", "f", "f", "f", "f", "f", "f"};
        List<Vector2d> startingPositions = List.of(new Vector2d(2,2), new Vector2d(3,4));

        Simulation simulation = new Simulation(startingPositions, OptionsParser.parseOptions(input));
        simulation.run();

        // Checking if directions are correct
        assertEquals(MapDirection.SOUTH, simulation.getAnimals().get(0).getDirection());
        assertEquals(MapDirection.NORTH, simulation.getAnimals().get(1).getDirection());

        // Checking if locations are correct
        assertTrue(simulation.getAnimals().get(0).isAt(new Vector2d(3, 0)));
        assertTrue(simulation.getAnimals().get(1).isAt(new Vector2d(2, 4)));

        // If both directions and locations of the animals are correct,
        // this also means that the input strings were handled correctly
    }

    @Test
    // Tests whether an empty array of instructions was correctly parsed
    // and whether running the simulation did nothing, as it should.
    // This also tests whether the starting values in the simulation's constructor were set up correctly
    void noInstructionsTest() {
        String[] input = {};
        List<Vector2d> startingPositions = List.of(new Vector2d(2,2), new Vector2d(3,4));

        Simulation simulation = new Simulation(startingPositions, OptionsParser.parseOptions(input));
        simulation.run();

        assertTrue(simulation.getAnimals().get(0).isAt(new Vector2d(2, 2)));
        assertTrue(simulation.getAnimals().get(1).isAt(new Vector2d(3, 4)));

        assertEquals(MapDirection.NORTH, simulation.getAnimals().get(0).getDirection());
        assertEquals(MapDirection.NORTH, simulation.getAnimals().get(1).getDirection());
    }

    @Test
    void boundTest() {
        List<Vector2d> upperRightAnimalLocation = List.of(new Vector2d(4, 4));
        List<MoveDirection> upperRightClipInstructions = List.of(
                // Try to clip through the upper bound
                MoveDirection.FORWARD,
                MoveDirection.FORWARD,
                // Try to clip through the bound on the right
                MoveDirection.RIGHT,
                MoveDirection.FORWARD,
                MoveDirection.FORWARD
        );

        List<Vector2d> lowerLeftAnimalLocation = List.of(new Vector2d(0, 0));
        List<MoveDirection> lowerLeftClipInstructions = List.of(
                // Try to clip through the bound on the left
                MoveDirection.LEFT,
                MoveDirection.FORWARD,
                MoveDirection.FORWARD,
                // Try to clip through the lower bound
                MoveDirection.LEFT,
                MoveDirection.FORWARD,
                MoveDirection.FORWARD
        );

        Simulation upperRightClipSimulation = new Simulation(upperRightAnimalLocation, upperRightClipInstructions);
        upperRightClipSimulation.run();
        Simulation lowerLeftClipSimulation = new Simulation(lowerLeftAnimalLocation, lowerLeftClipInstructions);
        lowerLeftClipSimulation.run();

        // Check if the animals are still contained in bounds
        assertTrue(upperRightClipSimulation.getAnimals().getFirst().isAt(new Vector2d(4, 4)));
        assertTrue(lowerLeftClipSimulation.getAnimals().getFirst().isAt(new Vector2d(0, 0)));

        // Check if the animals have the correct directions, just in case this test was set up incorrectly
        assertEquals(MapDirection.EAST, upperRightClipSimulation.getAnimals().getFirst().getDirection());
        assertEquals(MapDirection.SOUTH, lowerLeftClipSimulation.getAnimals().getFirst().getDirection());
    }
}
