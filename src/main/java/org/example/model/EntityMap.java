package org.example.model;

import lombok.Getter;
import lombok.Setter;
import org.example.Cell;
import org.example.exception.CellHasIllegalParams;
import org.example.exception.CellIsAlreadyOccupiedException;
import org.example.model.creatures.Herbivore;
import org.example.model.creatures.Predator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Getter
@Setter
public class EntityMap {
    private final Map<Cell, Entity> entities = new HashMap<>();

    private final int maxRow;
    private final int maxCol;

    private int treeCount = 10;
    private int rockCount = 10;
    private int grassCount = 50;
    private int herbivoreCount = 7;
    private int predatorCount = 1;


    public EntityMap(int maxRow, int maxCol) {
        this.maxRow = maxRow;
        this.maxCol = maxCol;
    }

    public boolean isCellCorrect(Cell cell) {
        return cell.getRow() >= 0 && cell.getRow() < maxRow &&
                cell.getCol() >= 0 && cell.getCol() < maxCol;
    }


    public void addEntity(Entity entity) throws CellIsAlreadyOccupiedException, CellHasIllegalParams {

        Cell cell = entity.getCell();

        if (!isCellCorrect(cell)) {
            throw new CellHasIllegalParams("Координаты Cell не подходят под размер карты");
        }

        if (entities.containsKey(cell)) {
            throw new CellIsAlreadyOccupiedException("Ячейка " + cell + " занята");
        } else {
            entities.put(cell, entity);
        }
    }

    public Optional<Entity> getEntity(Cell cell) throws CellHasIllegalParams {
        if (!isCellCorrect(cell)) {
            throw new CellHasIllegalParams("Координаты Cell не подходят под размер карты");
        }

        return Optional.ofNullable(entities.get(cell));
    }

    public boolean updateEntityCell(Entity entity, Cell newCell) throws CellHasIllegalParams, CellIsAlreadyOccupiedException {
        if (!canEntityMoveToCell(entity, newCell)) {
            return false;
        }

        // Если цель - трава, вызываем eatGrass
        Entity target = entities.get(newCell);
        if (entity instanceof Herbivore herbivore && target instanceof Grass grass) {
            herbivore.eat(grass, this);
            return true;
        }

        if (entity instanceof Predator predator && target instanceof Herbivore herbivore) {
            predator.attack(herbivore);
            if (herbivore.getHealthPoints() == 0) {
                predator.eat(herbivore, this);
            }
            return true;
        }

        // Удаляем сущность со старой ячейки
        deleteEntity(entity);
        // Обновляем позицию сущности
        entity.setCell(newCell);
        // Добавляем на новую ячейку
        addEntity(entity);

        return true;
    }

    public boolean canEntityMoveToCell(Entity mover, Cell cell) {
        if (!isCellCorrect(cell)) return false;

        Entity target = entities.get(cell);

        // Травоядные могут "перемещаться" на траву (фактически - съедать её)
        if (mover instanceof Herbivore && target instanceof Grass) {
            return true;
        }

        // Разрешаем "движение" на ту же ячейку, где уже находится mover
        if (mover.getCell().equals(cell)) return true;

        Entity entity = entities.get(cell);
        if (entity == null) return true; // пустая ячейка

        // Добавляем проверку для травы
        if (entity instanceof Grass && mover instanceof Herbivore) return true;

        return entity.isPassableFor(mover);
    }

    public boolean deleteEntity(Entity entity) throws CellHasIllegalParams {
        Cell cell = entity.getCell();

        if (!isCellCorrect(cell)) {
            throw new CellHasIllegalParams("Координаты Cell не подходят под размер карты");
        }

        Entity occupant = entities.get(cell);

        if (occupant != null && occupant.equals(entity)) {
            entities.remove(cell);
            System.out.println("Удалена сущность " + entity + " с ячейки " + cell);
            return true;
        } else {
            System.out.println("Сущность для удаления не найдена на ячейке " + cell);
            return false;
        }
    }

    public List<Entity> getEntitiesByType(Class<? extends Entity> clazz) {
        return entities.values().stream()
                .filter(clazz::isInstance)
                .collect(Collectors.toList());
    }

    public void printMap() throws CellHasIllegalParams {
        for (int r = 0; r < maxRow; r++) {
            for (int c = 0; c < maxCol; c++) {
                Cell cell = new Cell(r, c);

                this.getEntity(cell).ifPresentOrElse(
                        entity -> System.out.print(entity.getSymbol()),
                        () -> System.out.print("⬜"));
            }
            System.out.println();
        }
    }
}
