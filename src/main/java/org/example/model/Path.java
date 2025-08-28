package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.Cell;

import java.util.List;

@AllArgsConstructor
public class Path {
    @Getter
    private Entity entity;
    @Getter
    private List<Cell> path;
}
