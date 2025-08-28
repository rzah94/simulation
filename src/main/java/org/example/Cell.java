package org.example;

import lombok.*;

@EqualsAndHashCode
@AllArgsConstructor
@ToString
public class Cell {
    @Getter
    private final int row;
    @Getter
    private final int col;
}
