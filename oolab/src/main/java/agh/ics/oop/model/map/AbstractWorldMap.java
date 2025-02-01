package agh.ics.oop.model.map;

import agh.ics.oop.model.data.Boundary;
import agh.ics.oop.model.data.IncorrectPositionException;
import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.data.Vector2d;
import agh.ics.oop.model.entity.Animal;
import agh.ics.oop.model.entity.WorldElement;
import agh.ics.oop.model.util.MapChangeListener;
import agh.ics.oop.model.util.MapVisualizer;

import java.util.*;

public abstract class AbstractWorldMap implements WorldMap {
    protected final UUID id = UUID.randomUUID();
    protected Map<Vector2d, Animal> animals = new HashMap<>();
    protected Collection<MapChangeListener> listeners = new LinkedHashSet<>();

    public Collection<Animal> getAnimals() {
        return animals.values();
    }

    public Collection<WorldElement> getElements() {
        return new ArrayList<>(getAnimals());
    }

    abstract public Boundary getCurrentBounds();

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public String toString() {
        MapVisualizer vis = new MapVisualizer(this);
        Boundary boundary = getCurrentBounds();
        return vis.draw(boundary.lowerLeft(), boundary.upperRight());
    }

    public void registerChangeObserver(MapChangeListener listener) {
        listeners.add(listener);
    }

    public void deregisterChangeObserver(MapChangeListener listener) {
        if (!listeners.contains(listener)) {
            throw new NoSuchElementException("Attempting to deregister an observer that is not registered.");
        }
        listeners.remove(listener);
    }

    private void mapChanged(String msg) {
        for (MapChangeListener listener: listeners) {
            listener.mapChanged(this, msg);
        }
    }

    public void place(Animal animal) throws IncorrectPositionException {
        Vector2d location = animal.getLocation();

        if (!canMoveTo(location)) {
            throw new IncorrectPositionException(location);
        }

        mapChanged("Animal placed at " + location);
        animals.put(location, animal);
    }

    public void move(Animal animal, MoveDirection direction) {
        Vector2d previousLocation = animal.getLocation();
        Vector2d newLocation = animal.move(direction, this);
        if (!newLocation.equals(previousLocation)) {
            animals.put(newLocation, animals.remove(previousLocation));
        }
        mapChanged("An animal has moved or turned and is now at " + newLocation);
    }

    public boolean canMoveTo(Vector2d position) {
        return !animals.containsKey(position);
    }

    public WorldElement objectAt(Vector2d position) {
        return animals.get(position);
    }

    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position);
    }
}
