package org.example;

import enumeration.Direction;
import enumeration.Mode;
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

    private static Map<String, Coordinate> posToCoord = new HashMap<>();

    public static void main(String[] args) {
        IFactory factory = new FactoryDoubled();
        Model model = new Model(factory.emptyState());
        afficherPlateau(model);

        model = placerAnneauxAleatoires(model.clone());

        Scanner scanner = new Scanner(System.in);

        while (true) {
            afficherPlateau(model);

            if (model.getCurrentState().winner() != null) {
                System.out.println("Gagnant : " + model.getCurrentState().winner());
                break;
            }

            System.out.println("Tour de : " + model.getTurn());

            Coordinate from = null;
            while (from == null) {
                System.out.print("Ring (row col) : ");
                int r = scanner.nextInt(), c = scanner.nextInt();
                Coordinate candidate = new CoordinateDoubled(r, c);
                if (!model.isInField(candidate)) {
                    System.out.println("Case hors terrain, réessaie.");
                } else if (!(model.getTokenAt(candidate) instanceof Ring)) {
                    System.out.println("Pas d'anneau ici, réessaie.");
                } else if (((Ring) model.getTokenAt(candidate)).getTeam() != model.getTurn()) {
                    System.out.println("Cet anneau n'est pas le tien, réessaie.");
                } else {
                    from = candidate;
                }
            }

            Set<Coordinate> moves = model.getCurrentState().availableMoves(from);
            System.out.print("Cases accessibles : ");
            for (Coordinate m : moves) {
                Point p = m.to2DCoordinate();
                System.out.print("[" + p.x() + "," + p.y() + "] ");
            }
            System.out.println();

            Coordinate to = null;
            while (to == null) {
                System.out.print("Vers (row col) : ");
                int r = scanner.nextInt(), c = scanner.nextInt();
                Coordinate candidate = new CoordinateDoubled(r, c);
                if (!moves.contains(candidate)) {
                    System.out.println("Case non accessible, réessaie.");
                } else {
                    to = candidate;
                }
            }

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
        }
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

        System.out.print("    ");
        for (int c = minCol; c <= maxCol; c++) {
            System.out.printf("%3d", c);
        }
        System.out.println();

        for (int r = minRow; r <= maxRow; r++) {
            System.out.printf("%2d  ", r);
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
                    char symbol;
                    if (token == null)                 symbol = '□';
                    else if (token instanceof Ring rg) symbol = rg.getTeam() == Team.WHITE ? '◎' : '◉';
                    else if (token instanceof Pawn pw) symbol = pw.getTeam() == Team.WHITE ? '○' : '●';
                    else                               symbol = '□';
                    System.out.printf("  %c", symbol);
                }
            }
            System.out.println();
        }
        System.out.println();
    }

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
                state = state.toggleToken(c, Team.WHITE, Ring.class);
                placesWhite++;
            }
        }

        int placesBlack = 0;
        while (placesBlack < 5) {
            Coordinate c = cases.get(index++);
            if (state.board().get(c) == null) {
                state = state.toggleToken(c, Team.BLACK,Ring.class);
                placesBlack++;
            }
        }

        model.setCurrentState(state);
        return model;
    }

}
