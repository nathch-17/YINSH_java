package org.example.model.tokens;

import org.example.model.Team;

public class Ring extends Token{
    public Ring(Team color) {
        super(color);
    }

    /**
     * Obtenir une représentation visuelle d'un anneau
     * @return un texte
     */
    @Override
    public String charRepr() {
        if (team == Team.BLACK) {
            return "O";
        } else {
            return "o";
        }
    }

    /**
     * Dupliqué un anneau
     * @return une piece du jeu
     */
    @Override
    public Token clone() {
        return new Ring(team);
    }


}
