package org.example;

import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import org.example.ia.John;
import org.example.model.Model;
import org.example.model.Team;
import org.example.model.actions.Action;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.factory.FactoryDoubled;
import org.example.model.factory.IFactory;
import org.example.model.state.State;

import java.util.Scanner;
import java.util.Set;

public class CUIMainIA {
    public static void main(String[] args) {
        IFactory factory = new FactoryDoubled();
        Model model = new Model(factory.emptyState());
        CUIMain.placerAnneauxAleatoires(model);

        John john = new John(Team.BLACK); // John joue noir
        Scanner scanner = new Scanner(System.in);

        while (true) {
            CUIMain.afficherPlateau(model);
            if (model.getCurrentState().winner() != null) {
                System.out.println("Gagnant : " + model.getCurrentState().winner());
                break;
            }

            if (model.getTurn() == Team.WHITE) {
                // Tour humain
                System.out.print("From (row col) : ");
                int fR = scanner.nextInt(), fC = scanner.nextInt();
                System.out.print("To   (row col) : ");
                int tR = scanner.nextInt(), tC = scanner.nextInt();
                model.moveRing(new CoordinateDoubled(fR, fC), new CoordinateDoubled(tR, tC));
            } else {
                // Tour de John
                State currentState = (State) model.getCurrentState();
                System.out.println("John réfléchit...");
                Action action = john.chooseMove(currentState);
                if (action instanceof Move m)
                    model.moveRing(m.getFrom(), m.getTo());
                else if (action instanceof RemoveLine rl)
                    model.removeLine(rl.getLine(), rl.getRing());
            }

            // Retrait de ligne si nécessaire
            while (!model.getCurrentState().lines().isEmpty()) {
                State currentState = (State) model.getCurrentState();
                CUIMain.afficherPlateau(model);
                if (model.getTurn() == Team.WHITE) {
                    System.out.print("Anneau à retirer (row col) : ");
                    int rR = scanner.nextInt(), rC = scanner.nextInt();
                    Set<Coordinate> line = model.getCurrentState().lines().get(0);
                    model.removeLine(line, new CoordinateDoubled(rR, rC));
                } else {
                    Action action = john.chooseMove(currentState);
                    if (action instanceof RemoveLine rl)
                        model.removeLine(rl.getLine(), rl.getRing());
                }
            }
        }
    }
}
