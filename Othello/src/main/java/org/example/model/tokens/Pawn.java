package org.example.model.tokens;

import org.example.model.Team;

public class Pawn extends Token {

    public Pawn(Team color) {
        super(color);
    }

    /**
     * change la team d'un pions
     */
    public void changeTeam(){
        if (team == Team.BLACK) {
            this.team = Team.WHITE;
        } else {
            this.team = Team.BLACK;
        }
    }

    /**
     * obtenir une représentation visuelle d'un pion
     * @return
     */
    @Override
    public String charRepr() {
        if (team == Team.BLACK) {
            return "x";
        } else {
            return ".";
        }
    }

    /**
     * dupliqué un pions
     * @return
     */
    @Override
    public Token clone() {
        return new Pawn(team);
    }
}
