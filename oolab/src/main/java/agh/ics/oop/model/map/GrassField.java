package agh.ics.oop.model.map;

import agh.ics.oop.model.data.Boundary;
import agh.ics.oop.model.data.Vector2d;
import agh.ics.oop.model.entity.Grass;
import agh.ics.oop.model.entity.WorldElement;
import agh.ics.oop.model.util.RandomPositionGenerator;

import java.util.Collection;
import java.util.HashMap;

import static java.lang.Math.sqrt;

public class GrassField extends AbstractWorldMap {
    private final HashMap<Vector2d, Grass> grasses = new HashMap<>();

    public GrassField(int n) {
        int grassBound = (int) sqrt(10 * n);
        for (Vector2d v: new RandomPositionGenerator(grassBound, grassBound, n)) {
            grasses.put(v, new Grass(v));
        }
    }

    @Override
    public Boundary getCurrentBounds() {
        Vector2d lowerLeft = grasses.keySet().iterator().next();
        Vector2d upperRight = grasses.keySet().iterator().next();

        for (Vector2d p: grasses.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(p);
            upperRight = upperRight.upperRight(p);
        }

        for (Vector2d p: animals.keySet()) {
            lowerLeft = lowerLeft.lowerLeft(p);
            upperRight = upperRight.upperRight(p);
        }

        return new Boundary(lowerLeft, upperRight);
    }

    public Collection<Grass> getGrass() {
        return grasses.values();
    }

    @Override
    public Collection<WorldElement> getElements() {
        Collection<WorldElement> elements = super.getElements();
        elements.addAll(getGrass());
        return elements;
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return super.isOccupied(position) || grasses.containsKey(position);
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        WorldElement located = super.objectAt(position);
        if (located == null) {
            located = grasses.get(position);
        }
        return located;
    }
}
