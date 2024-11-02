package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;

import java.util.ArrayList;
import java.util.List;

public class Simulation {
    // An ArrayList seems to be the best option here, as iterating over an array is faster
    // and since java (to my knowledge) sadly doesn't give you any nice ways of iterating over a List 
    // other than indexing it, O(1) indexing time is ideal
    private final ArrayList<Animal> animals;
    private final ArrayList<MoveDirection> moves;

    public Simulation(List<Vector2d> startingPositions, List<MoveDirection> moves) {
        animals = new ArrayList<>();
        for (Vector2d pos: startingPositions) {
            animals.add(new Animal(pos));
        }
        this.moves = new ArrayList<>(moves);
    }

    public void run() {
        for (int i = 0; i < moves.size(); i++) {
            int animalIdx = i % animals.size();
            animals.get(animalIdx).move(moves.get(i));
            // The script tells me to include the animal's direction in toString, so it's also printed here
            System.out.println("Zwierzę " + animalIdx + " : " + animals.get(animalIdx));
        }
    }

    public ArrayList<Animal> getAnimals() {
        return animals;
    }
}
