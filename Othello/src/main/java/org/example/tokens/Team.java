package org.example.tokens;

import java.awt.*;

public enum Team {
    BLACK, WHITE;

    private Color color;

    public Color getColor(){
        return this.color;
    }

    public Team other(){
        if (this == BLACK) {
            return WHITE;
        } else {
            return BLACK;
        }
    }
}
