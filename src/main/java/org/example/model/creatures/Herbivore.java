package org.example.model.creatures;

import org.example.Cell;
import org.example.PathFinder;
import org.example.exception.CellHasIllegalParams;
import org.example.exception.CellIsAlreadyOccupiedException;
import org.example.model.Entity;
import org.example.model.EntityMap;
import org.example.model.Grass;
import org.example.model.Path;

import java.util.List;
import java.util.Optional;

public class Herbivore extends Creature {

    public Herbivore(Cell cell, int speed, int healthPoints) {
        super(cell, speed, healthPoints);
    }

    @Override
    public void makeMove(EntityMap map) {

        List<Entity> targets = map.getEntitiesByType(Grass.class);

        MovementHelper.moveToTarget(this, map, targets, () -> {
            System.out.println("Травоядное " + this + " нашло траву");
        });
    }

    @Override
    public String getSymbol() {
        return "\uD83D\uDC11";
    }

    @Override
    public boolean isPassableFor(Entity seeker) {

        // травоядные не проходят через других травоядных
        if (seeker instanceof Herbivore) return false;

        // хищники могут проходить через травоядных
        if (seeker instanceof Predator) return true;

        return false;
    }
}
