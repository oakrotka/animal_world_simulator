package agh.ics.oop;

import agh.ics.oop.model.data.IncorrectPositionException;
import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.data.Vector2d;
import agh.ics.oop.model.entity.Animal;
import agh.ics.oop.model.map.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class Simulation implements Runnable {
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
            try {
                Animal herbert = new Animal(pos);
                map.place(herbert);
                animals.add(herbert);
            } catch (IncorrectPositionException e) {
                System.out.println("Position " + pos + " ignored. Reason: " + e);
            }
        }
        this.moves = new ArrayList<>(moves);
    }

    @Override
    public void run() {
        for (int i = 0; i < moves.size(); i++) {
            int animalIdx = i % animals.size();
            map.move(animals.get(animalIdx), moves.get(i));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                return;
            }
        }
    }

    public ArrayList<Animal> getAnimals() {
        return animals;
    }
}
