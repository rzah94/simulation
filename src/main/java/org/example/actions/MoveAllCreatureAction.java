package org.example.actions;

import org.example.model.Entity;
import org.example.model.EntityMap;
import org.example.model.creatures.Creature;

import java.util.List;

public class MoveAllCreatureAction implements Action {
    @Override
    public void execute(EntityMap map) {

        List<Entity> creatures = map.getEntitiesByType(Creature.class);

        creatures.forEach(entity -> ((Creature) entity).makeMove(map));
    }
}
