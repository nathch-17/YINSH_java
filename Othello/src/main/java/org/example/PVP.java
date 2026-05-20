package org.example;

import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import iut.sae.Point;
import org.example.model.Model;
import org.example.model.Team;
import org.example.model.factory.FactoryDoubled;
import org.example.model.factory.IFactory;
import org.example.model.state.IState;
import org.example.model.state.State;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;

import static org.example.CUI.afficherPlateau;
import static org.example.util.InputControl.verifEntry;

public class PVP {

    /**
     * Gère la phase de jeu, les tours et vérifie qui les actions effectué sont autorisé
     * Se termine quand une des équipes a retiré 3 anneaux
     */
    public static void start() {
        IFactory factory = new FactoryDoubled();
        Model model = new Model(factory.emptyState());

        model = phasePlacement(model.clone());

        while (true) {
            afficherPlateau(model);

            if (model.getCurrentState().winner() != null) {
                System.out.println("Gagnant : " + model.getCurrentState().winner());
                break;
            }

            System.out.println("Tour de : " + model.getTurn());

            Coordinate from = null;
            while (from == null) {
                int r = verifEntry("Depuis ligne : ");
                int c = verifEntry("Depuis colonne : ");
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
            System.out.print("Cases disponible : ");
            for (Coordinate m : moves) {
                Point p = m.to2DCoordinate();
                System.out.print("[" + p.x() + "," + p.y() + "] ");
            }
            System.out.println();

            Coordinate to = null;
            while (to == null) {
                int r = verifEntry("Vers ligne : ");
                int c = verifEntry("Vers colonne : ");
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
                System.out.println("Ligne créée ! Choisissez un anneau à retirer : ");
                int rRow = verifEntry("Ligne :");
                int rCol = verifEntry("Colonne :");
                Coordinate ring = new CoordinateDoubled(rRow, rCol);

                Set<Coordinate> line = model.getCurrentState().lines().get(0);
                model.removeLine(line, ring);
            }
        }
    }

    /**
     * Gère la phase de placement initiale des anneaux pour les deux équipes.
     * Chaque équipe doit placer 5 anneaux au début de la partie.
     * @param model de depart
     * @return le nouveau modèle du jeu apres placement
     */
    static public Model phasePlacement(Model model) {
        int anneauxMax = 5;
        int anneauxBlancsPlaces = 0;
        int anneauxNoirsPlaces = 0;

        System.out.println("\n=================== DEBUT DE LA PHASE DE PLACEMENT ===================");

        while (anneauxBlancsPlaces < anneauxMax || anneauxNoirsPlaces < anneauxMax) {

            IState currentState = model.getCurrentState();
            Team equipeCourante = currentState.turn();

            if (equipeCourante == Team.WHITE && anneauxBlancsPlaces >= anneauxMax) {
                System.out.println("Les Blancs ont placé tous leurs anneaux. Passage aux Noirs...");
                IState suivant = new State(currentState.board(), Team.BLACK, currentState.lines(), ((State)currentState).getMode());
                model.setCurrentState(suivant);
                continue;
            }

            if (equipeCourante == Team.BLACK && anneauxNoirsPlaces >= anneauxMax) {
                System.out.println("Les Noirs ont placé tous leurs anneaux. Passage aux Blancs...");
                IState suivant = new State(currentState.board(), Team.WHITE, currentState.lines(), ((State)currentState).getMode());
                model.setCurrentState(suivant);
                continue;
            }

            CUI.afficherPlateau(model);
            System.out.println("C'est au tour de l'équipe : " + equipeCourante);

            int ligne = org.example.util.InputControl.verifEntry("Entrez l'indice de la ligne : ");
            int colonne = org.example.util.InputControl.verifEntry("Entrez l'indice de la colonne : ");

            Coordinate coordSaisie = null;
            Map<Coordinate, Token> board = currentState.board();

            for (Coordinate c : board.keySet()) {
                iut.sae.Point p = c.to2DCoordinate();
                if (p.x() == ligne && p.y() == colonne) {
                    coordSaisie = c;
                    break;
                }
            }

            if (coordSaisie == null) {
                System.out.println("Erreur : Ces coordonnées ne correspondent à aucune case du plateau. Recommencez.\n");
                continue;
            }

            if (board.get(coordSaisie) != null) {
                System.out.println("Erreur : Cette case est déjà occupée. Recommencez.\n");
                continue;
            }

            IState etatAvecAnneau = currentState.toggleToken(coordSaisie, equipeCourante, org.example.model.tokens.Ring.class);

            Team prochainTour = (equipeCourante == Team.WHITE) ? Team.BLACK : Team.WHITE;

            IState etatFinal = new State(etatAvecAnneau.board(), prochainTour, etatAvecAnneau.lines(), ((State)etatAvecAnneau).getMode());
            model.setCurrentState(etatFinal);

            if (equipeCourante == Team.WHITE) {
                anneauxBlancsPlaces++;
                System.out.println("✓ Anneau BLANC placé (" + anneauxBlancsPlaces + "/" + anneauxMax + ").\n");
            } else {
                anneauxNoirsPlaces++;
                System.out.println("✓ Anneau NOIR placé (" + anneauxNoirsPlaces + "/" + anneauxMax + ").\n");
            }
        }

        CUI.afficherPlateau(model); //
        System.out.println("\n=================== FIN DE LA PHASE DE PLACEMENT ===================");
        return model;
    }

}
