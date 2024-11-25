package agh.ics.oop.model.util;

import agh.ics.oop.model.data.Vector2d;

import java.util.Iterator;
import java.util.Random;

// Poproszę marchewkę
public class RandomPositionGenerator implements Iterable<Vector2d>, Iterator<Vector2d> {
    private final int grassCount;
    private int iterationPos = 0;
    private final int widthBound;
    private final int[] positionsLeft;
    private final Random rng = new Random();

    public RandomPositionGenerator(int maxWidth, int maxHeight, int grassCount) {
        this.grassCount = grassCount;
        widthBound = maxWidth + 1;
        positionsLeft = new int[widthBound * (maxHeight + 1)];
        for (int i = 0; i  < positionsLeft.length; i++) {
            positionsLeft[i] = i;
        }
    }

    @Override
    public Iterator<Vector2d> iterator() {
        return this;
    }

    @Override
    public boolean hasNext() {
        return iterationPos < grassCount;
    }

    @Override
    public Vector2d next() {
        int idx = iterationPos + rng.nextInt(positionsLeft.length - iterationPos);

        int x = positionsLeft[idx] % widthBound;
        int y = positionsLeft[idx] / widthBound;

        int tmp = positionsLeft[iterationPos];
        positionsLeft[iterationPos] = positionsLeft[idx];
        positionsLeft[idx] = tmp;

        iterationPos++;

        return new Vector2d(x, y);
    }
}
