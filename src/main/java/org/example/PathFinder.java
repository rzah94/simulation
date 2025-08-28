package org.example;

import org.example.exception.CellHasIllegalParams;
import org.example.model.Entity;
import org.example.model.EntityMap;
import org.example.model.Grass;
import org.example.model.Path;

import java.util.*;

public class PathFinder {

    public static Optional<Path> findNearestPath(Entity seeker, List<Entity> targetEntities, EntityMap map) {

        if (targetEntities == null || targetEntities.isEmpty()) {
            System.out.println("Список целевых сущностей пуст");
            return Optional.empty();
        }

        Entity foundEntity = null;
        int stepsToEntity = Integer.MAX_VALUE;
        List<Cell> pathToEntity = null;

        for (Entity target : targetEntities) {
            try {
                List<Cell> path = PathFinder.findPath(seeker, target, map);

                if (path.size() < stepsToEntity) {
                    stepsToEntity = path.size();
                    foundEntity = target;
                    pathToEntity = path;
                }
            } catch (CellHasIllegalParams e) {
                System.err.println("Ошибка при поиске пути: " + e.getMessage());
                continue; // Пропускаем текущую сущность и продолжаем поиск
            }
        }

        if (pathToEntity == null || pathToEntity.isEmpty() || foundEntity == null) {
            System.out.println("Нет подходящего пути к целевым сущностям");
            return Optional.empty();
        }

        return Optional.of(new Path(foundEntity, pathToEntity));
    }


    /**
     * Ищет кратчайший путь от startCell до targetCell на карте map.
     * Возвращает список ячеек пути, включая startCell и targetCell.
     * Если путь не найден — возвращает пустой список.
     */
    public static List<Cell> findPath(Entity seeker, Entity wanted, EntityMap map) throws CellHasIllegalParams {

        Set<Cell> visited = new HashSet<>();
        Queue<Cell> queue = new LinkedList<>();
        Map<Cell, Cell> cameFrom = new HashMap<>();

        Cell startCell = seeker.getCell();
        Cell targetCell = wanted.getCell();

        queue.add(startCell);
        visited.add(startCell);
        cameFrom.put(startCell, null);

        while (!queue.isEmpty()) {
            Cell currentCell = queue.poll();

            // проверить, не является ли текущий узел целевым
            if (currentCell.equals(targetCell)) {

                // Восстановление пути
                List<Cell> path = new ArrayList<>();
                Cell step = currentCell;
                while (step != null) {
                    path.add(step);
                    step = cameFrom.get(step);
                }
                Collections.reverse(path);
                return path;
            }

            for (Cell neighborCell : getNeighbors(currentCell, map)) {

                if (!visited.contains(neighborCell)) {

                    Optional<Entity> entityOnNeighbor = map.getEntity(neighborCell);

                    // Проверка проходимости клетки
                    if (entityOnNeighbor.map(entity -> entity.isPassableFor(seeker)).orElse(true)) {
                        visited.add(neighborCell);
                        queue.add(neighborCell);
                        cameFrom.put(neighborCell, currentCell);
                    }
                }
            }

        }

        return Collections.emptyList();
    }

    private static List<Cell> getNeighbors(Cell cell, EntityMap map) {

        List<Cell> neighbors = new ArrayList<>();

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int[] direction : directions) {
            Cell neighbor = new Cell(cell.getRow() + direction[0], cell.getCol() + direction[1]);

            if (map.isCellCorrect(neighbor)) {
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }
}
