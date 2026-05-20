package org.example.model;

import java.awt.*;

public enum Team {
    BLACK(Color.BLACK), WHITE(Color.WHITE);

    private Color color;

    Team(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }

    public Team other() {
        if (this == BLACK) {
            return WHITE;
        } else {
            return BLACK;
        }
    }
}
