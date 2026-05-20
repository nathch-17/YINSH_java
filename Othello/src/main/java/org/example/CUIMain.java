package org.example;

import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import iut.sae.Point;
import org.example.model.Model;
import org.example.model.Team;
import org.example.model.factory.FactoryDoubled;
import org.example.model.factory.IFactory;
import org.example.model.state.IState;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;

public class CUIMain {

    public static void main(String[] args) {
        IFactory factory = new FactoryDoubled();
        Model model = new Model(factory.emptyState());
        afficherPlateau(model);
/*
        Model newmodel = placerAnneauxAleatoires(model.clone());
        afficherPlateau(newmodel);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            afficherPlateau(model);

            if (model.getCurrentState().winner() != null) {
                System.out.println("Gagnant : " + model.getCurrentState().winner());
                break;
            }

            System.out.println("Tour de : " + model.getTurn());

            System.out.print("From (row col) : ");
            int fromRow = scanner.nextInt();
            int fromCol = scanner.nextInt();

            System.out.print("To (row col) : ");
            int toRow = scanner.nextInt();
            int toCol = scanner.nextInt();

            Coordinate from = new CoordinateDoubled(fromRow, fromCol);
            Coordinate to   = new CoordinateDoubled(toRow, toCol);

            model.moveRing(from, to);

            while (!model.getCurrentState().lines().isEmpty()) {
                afficherPlateau(model);
                System.out.println("Ligne créée ! Choisissez un anneau à retirer (row col) : ");
                int rRow = scanner.nextInt();
                int rCol = scanner.nextInt();
                Coordinate ring = new CoordinateDoubled(rRow, rCol);

                Set<Coordinate> line = model.getCurrentState().lines().get(0);
                model.removeLine(line, ring);
            }
        }*/
    }

    static void afficherPlateau(Model model) {
        Map<Coordinate, Token> board = model.getBoard();

        int minRow = Integer.MAX_VALUE, maxRow = Integer.MIN_VALUE;
        int minCol = Integer.MAX_VALUE, maxCol = Integer.MIN_VALUE;

        for (Coordinate c : board.keySet()) {
            Point p = c.to2DCoordinate();
            minRow = Math.min(minRow, p.x());
            maxRow = Math.max(maxRow, p.x());
            minCol = Math.min(minCol, p.y());
            maxCol = Math.max(maxCol, p.y());
        }

        int rows = maxRow - minRow + 1;
        int cols = maxCol - minCol + 1;
        char[][] grid = new char[rows][cols];
        for (char[] row : grid) Arrays.fill(row, ' ');

        for (Map.Entry<Coordinate, Token> entry : board.entrySet()) {
            Point p = entry.getKey().to2DCoordinate();
            int row = p.x() - minRow;
            int col = p.y() - minCol;

            Token token = entry.getValue();
            char symbol;
            if (token == null)                symbol = '□';
            else if (token instanceof Ring r)  symbol = r.getTeam() == Team.WHITE ? '◎' : '◉';
            else if (token instanceof Pawn pw) symbol = pw.getTeam() == Team.WHITE ? '○' : '●';
            else                               symbol = '□';

            grid[row][col] = symbol;
        }

        for (char[] row : grid){
            System.out.println(new String(row));

        }
        System.out.println();
    }
/*
    static Model placerAnneauxAleatoires(Model model) {
        Random random = new Random();

        List<Coordinate> cases = new ArrayList<>(model.getBoard().keySet());
        Collections.shuffle(cases, random);

        IState state = model.getCurrentState();
        int index = 0;

        int placesWhite = 0;
        while (placesWhite < 5) {
            Coordinate c = cases.get(index++);
            if (state.board().get(c) == null) {
                state = state.toggleToken(c, Ring.class, Team.WHITE);
                placesWhite++;
            }
        }

        int placesBlack = 0;
        while (placesBlack < 5) {
            Coordinate c = cases.get(index++);
            if (state.board().get(c) == null) {
                state = state.toggleToken(c, Ring.class, Team.BLACK);
                placesBlack++;
            }
        }

        model.setCurrentState(state);
        return model;
    }
 */
}
