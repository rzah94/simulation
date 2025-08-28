package org.example.model;

import lombok.Getter;
import lombok.Setter;
import org.example.Cell;

public abstract class Entity {
    @Getter @Setter
    private Cell cell;

    public abstract String getSymbol();

    public Entity(Cell cell) {
        this.cell = cell;
    }

    public boolean isPassableFor(Entity seeker) {
        return true;
    }
}
