package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class Simulation {
    // An ArrayList seems to be the best option here, as iterating over an array is faster
    // and since java (to my knowledge) sadly doesn't give you any nice ways of iterating over a List 
    // other than indexing it, O(1) indexing time is ideal
    private final ArrayList<Animal> animals;
    private final ArrayList<MoveDirection> moves;
    private final WorldMap map;

    public Simulation(List<Vector2d> startingPositions, List<MoveDirection> moves, WorldMap map) {
        this.map = map;
        animals = new ArrayList<>();
        for (Vector2d pos: startingPositions) {
            Animal herbert = new Animal(pos);
            animals.add(herbert);
            map.place(herbert);
        }
        this.moves = new ArrayList<>(moves);
    }

    public void run() {
        for (int i = 0; i < moves.size(); i++) {
            int animalIdx = i % animals.size();
            map.move(animals.get(animalIdx), moves.get(i));
            // The script tells me to include the animal's direction in toString, so it's also printed here
            // System.out.println("Zwierzę " + animalIdx + " : " + animals.get(animalIdx));
            System.out.println(animalIdx);
            System.out.println(moves.get(i));
            System.out.println(map);
        }
    }

    public ArrayList<Animal> getAnimals() {
        return animals;
    }
}
