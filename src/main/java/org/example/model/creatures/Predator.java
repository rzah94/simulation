package org.example.model.creatures;

import lombok.Getter;
import org.example.Cell;
import org.example.exception.CellHasIllegalParams;
import org.example.model.Entity;
import org.example.model.EntityMap;
import org.example.model.Grass;

import java.util.List;
import java.util.Optional;

public class Predator extends Creature {

    private final int attackPower;

    public Predator(Cell cell, int speed, int healthPoints, int attackPower) {
        super(cell, speed, healthPoints);
        this.attackPower = attackPower;
    }

    public int getAttackPower() {
        return attackPower;
    }

    @Override
    public void makeMove(EntityMap map) {
        List<Entity> targets = map.getEntitiesByType(Herbivore.class);

        MovementHelper.moveToTarget(this, map, targets, () -> {
            System.out.println("Хищник " + this + " нашел травоядное");
        });
    }

    public void attack(Herbivore herbivore) {
        herbivore.reduceHealthPoints(this.attackPower);
    }

    @Override
    public String getSymbol() {
        return "\uD83D\uDC05";
    }

    @Override
    public boolean isPassableFor(Entity seeker) {
        // хищники непроходимы для всех (даже для других хищников)
        return false;
    }
}
