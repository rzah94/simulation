package org.example.model.creatures;

import org.example.Cell;
import org.example.PathFinder;
import org.example.exception.CellHasIllegalParams;
import org.example.exception.CellIsAlreadyOccupiedException;
import org.example.model.Entity;
import org.example.model.EntityMap;
import org.example.model.Path;

import java.util.List;
import java.util.Optional;

public class MovementHelper {

    /**
     * Общая логика перемещения сущности к цели.
     *
     * @param creature   Сущность, которая перемещается.
     * @param map        Карта сущностей.
     * @param targets    Список целей для перемещения.
     * @param onReach    Действие, выполняемое при достижении цели.
     */
    public static void moveToTarget(Creature creature, EntityMap map, List<Entity> targets, Runnable onReach) {
        Optional<Path> maybePath = PathFinder.findNearestPath(creature, targets, map);

        if (maybePath.isEmpty()) {
            System.out.println("Нет ближайших целей для перемещения");
            return;
        }

        Path path = maybePath.get();

        // Пропускаем первую ячейку пути, если она совпадает с текущей позицией
        int startIndex = 0;
        if (path.getPath().get(0).equals(creature.getCell())) {
            startIndex = 1;
        }

        // Если сущность уже рядом с целью, выполняем действие onReach
        if (path.getPath().size() == 1) {
            onReach.run();
            return;
        }

        // Идем к цели
        int currentStep = 0;

        for (int i = startIndex; i < path.getPath().size(); i++) {
            if (currentStep >= creature.getSpeed()) {
                break;
            }

            Cell cellPath = path.getPath().get(i);

            System.out.println("Попытка перемещения " + creature + " на ячейку " + cellPath);

            if (!map.canEntityMoveToCell(creature, cellPath)) {
                System.out.println("Ячейка занята или непроходима: " + cellPath);
                break;
            }

            try {
                boolean moved = map.updateEntityCell(creature, cellPath);

                if (!moved) {
                    System.out.println("Невозможно переместиться в ячейку " + cellPath);
                    break;
                }

            } catch (CellHasIllegalParams | CellIsAlreadyOccupiedException e) {
                System.out.println("Не удалось переместиться в ячейку " + cellPath + ": " + e.getMessage());
                break;
            }

            System.out.println("Перемещение в ячейку: " + cellPath);
            currentStep++;
        }
    }
}
