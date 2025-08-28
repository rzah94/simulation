package org.example.actions;

import org.example.Cell;
import org.example.exception.CellHasIllegalParams;
import org.example.exception.CellIsAlreadyOccupiedException;
import org.example.model.*;
import org.example.model.creatures.Herbivore;
import org.example.model.creatures.Predator;

import java.util.Random;

public class InitPlaceEntitiesAction implements Action {

    private final Random random = new Random();

    private void placeEntities(final EntityMap map, Class<? extends Entity> entityClass, final int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Количество существ не может быть < 0");
        }

        int placed = 0;

        while (placed < count) {

            Cell cell = new Cell(random.nextInt(map.getMaxRow()), random.nextInt(map.getMaxCol()));

            try {
                Entity entity = null;

                if (entityClass == Tree.class) {
                    entity = new Tree(cell);
                } else if (entityClass == Rock.class) {
                    entity = new Rock(cell);
                } else if (entityClass == Grass.class) {
                    entity = new Grass(cell);
                } else if (entityClass == Herbivore.class) {
                    entity = new Herbivore(cell, 1, 6);
                } else if (entityClass == Predator.class) {
                    entity = new Predator(cell, 2, 10, 3);
                } else {
                    throw new IllegalArgumentException("Неизвестный entity");
                }

                map.addEntity(entity);
                placed++;
            } catch (CellIsAlreadyOccupiedException e) {
                // Клетка занята — пробуем другую
            } catch (CellHasIllegalParams e) {
                // Если координаты неправильные — выбрасываем RuntimeException
                throw new RuntimeException(e);
            }
        }
    }


    @Override
    public void execute(EntityMap map) {
        placeEntities(map, Tree.class, map.getTreeCount());
        placeEntities(map, Rock.class, map.getRockCount());
        placeEntities(map, Grass.class, map.getGrassCount());
        placeEntities(map, Herbivore.class, map.getHerbivoreCount());
        placeEntities(map, Predator.class, map.getPredatorCount());
    }

}
