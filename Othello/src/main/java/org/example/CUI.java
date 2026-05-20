package org.example;

import iut.sae.Coordinate;
import iut.sae.Point;
import org.example.model.Model;
import org.example.model.Team;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.Map;

public class CUI {
    /**
     * Affiche une version graphique de l'état actuelle de la grille de jeu
     * @param model du jeu
     */
    static void afficherPlateau(Model model) {
        Map<Coordinate, Token> board = model.getBoard();

        if (board == null || board.isEmpty()) {
            System.out.println("Plateau vide.");
            return;
        }

        int minRow = Integer.MAX_VALUE, maxRow = Integer.MIN_VALUE;
        int minCol = Integer.MAX_VALUE, maxCol = Integer.MIN_VALUE;

        for (Coordinate c : board.keySet()) {
            Point p = c.to2DCoordinate();
            minRow = Math.min(minRow, p.x());
            maxRow = Math.max(maxRow, p.x());
            minCol = Math.min(minCol, p.y());
            maxCol = Math.max(maxCol, p.y());
        }

        System.out.print("     ");
        for (int c = minCol; c <= maxCol; c++) {
            System.out.printf("%3d", c);
        }
        System.out.println();

        for (int r = minRow; r <= maxRow; r++) {
            System.out.printf("%2d    ", r);

            for (int c = minCol; c <= maxCol; c++) {
                Coordinate found = null;
                for (Coordinate coord : board.keySet()) {
                    Point p = coord.to2DCoordinate();
                    if (p.x() == r && p.y() == c) {
                        found = coord;
                        break;
                    }
                }

                if (found == null) {
                    System.out.print("   ");
                } else {
                    Token token = board.get(found);
                    String symbol;

                    if (token == null) {
                        symbol = "□ ";
                    } else if (token instanceof Ring rg) {
                        symbol = (rg.getTeam() == Team.WHITE ? "W" : "B") + " ";
                    } else if (token instanceof Pawn pw) { //
                        symbol = (pw.getTeam() == Team.WHITE ? "○" : "●") + " ";
                    } else {
                        symbol = "□ ";
                    }

                    System.out.printf(" %s", symbol);
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}
