package org.example;

import lombok.Getter;
import lombok.Setter;
import org.example.actions.Action;
import org.example.actions.InitPlaceEntitiesAction;
import org.example.actions.MoveAllCreatureAction;
import org.example.exception.CellHasIllegalParams;
import org.example.model.EntityMap;

import java.util.List;

@Getter
@Setter
public class Simulation {
    // для инициализации мира
    private List<Action> initActions = List.of(
            new InitPlaceEntitiesAction()
    );

    // для действий каждого хода
    private List<Action> turnActions = List.of(
            new MoveAllCreatureAction()
    );

    @Getter @Setter
    private boolean running = false; // флаг для бесконечного цикла

    // Счётчик ходов
    private int turnCounter = 0;
    private final EntityMap map;

    public Simulation(EntityMap map) {
        this.map = map;
    }

    public void initialize() {
        for (Action initAction: initActions) {
            initAction.execute(map);
        }
    }

    // просимулировать и отрендерить один ход
    public void nextTurn() {
        for (Action turnAction: turnActions) {
            turnAction.execute(map);
        }

        for (int i = 0; i < 20; i++) {
            System.out.println();
        }
        try {
            map.printMap();
        } catch (CellHasIllegalParams e) {
            throw new RuntimeException(e);
        }
    }

    // запустить бесконечный цикл симуляции и рендеринга
    public void startSimulation() {
        while (running) {
            nextTurn();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // приостановить бесконечный цикл симуляции и рендеринга
    public void pauseSimulation() {
        running = false;
    }
}
