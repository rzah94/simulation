package org.example.model;

import org.example.Cell;
import org.example.model.creatures.Herbivore;
import org.example.model.creatures.Predator;

public class Grass extends Entity {

    @Override
    public String getSymbol() {
        return "\uD83C\uDF3F";
    }

    public Grass(Cell cell) {
        super(cell);
    }

    @Override
    public boolean isPassableFor(Entity seeker) {

        if (seeker instanceof Herbivore) return true;

        // Трава непроходима для хищников
        if (seeker instanceof Predator) return false;

        return true;
    }
}
