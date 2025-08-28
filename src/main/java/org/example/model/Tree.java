package org.example.model;

import lombok.Getter;
import org.example.Cell;

public class Tree extends Entity {

    @Override
    public String getSymbol() {
        return "\uD83C\uDF33";
    }

    public Tree(Cell cell) {
        super(cell);
    }

    @Override
    public boolean isPassableFor(Entity seeker) {
        return false;
    }
}
