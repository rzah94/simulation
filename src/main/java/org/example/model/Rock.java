package org.example.model;

import lombok.Getter;
import org.example.Cell;

public class Rock extends Entity {

    @Override
    public String getSymbol() {
        return "⛰\uFE0F";
    }

    public Rock(Cell cell) {
        super(cell);
    }

    @Override
    public boolean isPassableFor(Entity seeker) {
        return false;
    }
}
