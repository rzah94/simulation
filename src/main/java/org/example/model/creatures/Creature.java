package org.example.model.creatures;

import org.example.Cell;
import org.example.exception.CellHasIllegalParams;
import org.example.model.Entity;
import org.example.model.EntityMap;
import org.example.model.Grass;

import java.util.Optional;

public abstract class Creature extends Entity {
    private final int speed;
    private int healthPoints;

    public Creature(Cell cell, int speed, int healthPoints) {
        super(cell);
        this.speed = speed;
        this.healthPoints = healthPoints;
    }

    public abstract void makeMove(EntityMap map);

    public int getSpeed() {
        return speed;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public void reduceHealthPoints(int damage) {
        if (this.healthPoints <= damage) {
            this.healthPoints = 0;
        } else {
            this.healthPoints -= damage;
        }
    }

    public void eat(Entity entity, EntityMap map) {
        try {
            Optional<Entity> entityOnCell = map.getEntity(entity.getCell());

            // Проверяем, есть ли сущность на ячейке
            if (entityOnCell.isPresent() && entityOnCell.get().getClass().equals(entity.getClass())) {
                // Удаляем сущность с карты
                map.deleteEntity(entityOnCell.get());
                System.out.println("Сущность успешно съедена!");
            } else {
                System.out.println("Сущность на ячейке отсутствует или не соответствует типу");
            }
        } catch (CellHasIllegalParams e) {
            throw new RuntimeException(e);
        }
    }
}
