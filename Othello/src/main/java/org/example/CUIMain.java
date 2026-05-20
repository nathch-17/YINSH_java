package org.example;

import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import iut.sae.Point;
import org.example.model.Model;
import org.example.model.Team;
import org.example.model.factory.FactoryDoubled;
import org.example.model.factory.IFactory;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;

public class CUIMain {

    public static void main(String[] args) {
    }

    static void afficherPlateau(Model model) {
        char[][] grid = new char[11][19];

        for (char[] row : grid) Arrays.fill(row, ' ');

        for (Map.Entry<Coordinate, Token> entry : model.getBoard().entrySet()) {
            Point p = entry.getKey().to2DCoordinate();
            char symbol;

            if (entry.getValue() == null) {
                symbol = '_';
            } else if (entry.getValue() instanceof Ring r) {
                symbol = r.getTeam() == Team.WHITE ? 'o' : 'O';
            } else if (entry.getValue() instanceof Pawn pw) {
                symbol = pw.getTeam() == Team.WHITE ? '.' : 'x';
            } else {
                symbol = '_';
            }

            grid[p.x()][p.y()] = symbol;
        }

        for (char[] row : grid) {
            System.out.println(new String(row));
        }
    }

    static void placerAnneauxAleatoires(Model model) {
        Random random = new Random();
        List<Coordinate> cases = new ArrayList<>(model.getBoard().keySet());

        int placesWhite = 0, placesBlack = 0;
        while (placesWhite < 5 || placesBlack < 5) {
            Coordinate c = cases.get(random.nextInt(cases.size()));
            if (model.getTokenAt(c) == null) {
                if (placesWhite < 5) {
                    placesWhite++;
                } else {
                    placesBlack++;
                }
            }
        }
    }
}
