package org.example.model.tokens;

import org.example.model.Team;

public class Pawn extends Token {

    public Pawn(Team color) {
        super(color);
    }

    public void changeTeam(){
        if (team == Team.BLACK) {
            this.team = Team.WHITE;
        } else {
            this.team = Team.BLACK;
        }
    }

    @Override
    public String charRepr() {
        if (team == Team.BLACK) {
            return "x";
        } else {
            return ".";
        }
    }

    @Override
    public Token clone() {
        return new Pawn(team);
    }
}
