package org.example;

import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import iut.sae.Point;
import org.example.ia.John;
import org.example.model.Model;
import org.example.model.Team;
import org.example.model.actions.Action;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.factory.FactoryDoubled;
import org.example.model.factory.IFactory;
import org.example.model.state.IState;
import org.example.model.state.State;
import org.example.model.tokens.Ring;
import org.example.model.tokens.Token;

import java.util.*;

import static org.example.CUI.afficherPlateau;
import static org.example.util.InputControl.verifEntry;


public class PVE {
    /**
     * Gère la phase de jeu, les tours et vérifie qui les actions effectué sont autorisé
     * Se termine quand le joueur a retiré 3 anneaux ou l'IA
     */
    public static void start() {
        IFactory factory = new FactoryDoubled();
        Model model = new Model(factory.emptyState());

        John john = new John(Team.BLACK); // John joue noir

        model = phasePlacementIA(model.clone(), john);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            afficherPlateau(model);
            if (model.getCurrentState().winner() != null) {
                System.out.println("Gagnant : " + model.getCurrentState().winner());
                break;
            }

            System.out.println("Tour de : " + model.getTurn());

            if (model.getTurn() == Team.WHITE) {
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
                System.out.print("Cases accessibles : ");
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
                    System.out.println("Ligne créée ! Choisissez un anneau à retirer (row col) : ");
                    int rRow = verifEntry("Ligne :");
                    int rCol = verifEntry("Colonne :");
                    Coordinate ring = new CoordinateDoubled(rRow, rCol);

                    Set<Coordinate> line = model.getCurrentState().lines().get(0);
                    model.removeLine(line, ring);
                }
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

            while (!model.getCurrentState().lines().isEmpty()) {
                State currentState = (State) model.getCurrentState();
                afficherPlateau(model);
                if (model.getTurn() == Team.WHITE) {
                    System.out.println("Ligne créée ! Choisissez un anneau à retirer : ");
                    int rRow = verifEntry("Ligne :");
                    int rCol = verifEntry("Colonne :");
                    Set<Coordinate> line = model.getCurrentState().lines().get(0);
                    model.removeLine(line, new CoordinateDoubled(rRow, rCol));
                } else {
                    Action action = john.chooseMove(currentState);
                    if (action instanceof RemoveLine rl)
                        model.removeLine(rl.getLine(), rl.getRing());
                }
            }
        }
    }

    /**
     * Gère la phase de placement initiale où l'Humain place les Blancs
     * et l'IA (John) place automatiquement les Noirs.
     * @param model du jeu
     * @param botJohn instance de l'IA
     * @return le nouveau model après placement
     */
    static public Model phasePlacementIA(Model model, John botJohn) {
        int anneauxMax = 5;
        int anneauxBlancsPlaces = 0;
        int anneauxNoirsPlaces = 0;

        System.out.println("\n=================== DEBUT DE LA PHASE DE PLACEMENT ===================\n");

        while (anneauxBlancsPlaces < anneauxMax || anneauxNoirsPlaces < anneauxMax) {

            IState currentState = model.getCurrentState();
            Team equipeCourante = currentState.turn();

            if (equipeCourante == Team.WHITE && anneauxBlancsPlaces >= anneauxMax) {
                IState suivant = new State(currentState.board(), Team.BLACK, currentState.lines(), ((State)currentState).getMode());
                model.setCurrentState(suivant);
                continue;
            }

            if (equipeCourante == Team.BLACK && anneauxNoirsPlaces >= anneauxMax) {
                IState suivant = new State(currentState.board(), Team.WHITE, currentState.lines(), ((State)currentState).getMode());
                model.setCurrentState(suivant);
                continue;
            }

            CUI.afficherPlateau(model);

            Coordinate coordChoisie = null;

            if (equipeCourante == Team.WHITE) {
                System.out.println("C'est au tour de l'équipe : " + equipeCourante);
                int ligne = org.example.util.InputControl.verifEntry("Entrez la ligne : ");
                int colonne = org.example.util.InputControl.verifEntry("Entrez la colonne : ");

                Map<Coordinate, Token> board = currentState.board();
                for (Coordinate c : board.keySet()) {
                    iut.sae.Point p = c.to2DCoordinate();
                    if (p.x() == ligne && p.y() == colonne) {
                        coordChoisie = c;
                        break;
                    }
                }

                if (coordChoisie == null) {
                    System.out.println("Erreur : Coordonnées hors du plateau. Recommencez.\n");
                    continue;
                }

                if (board.get(coordChoisie) != null) {
                    System.out.println("Erreur : Cette case est déjà occupée. Recommencez.\n");
                    continue;
                }

                IState etatAvecAnneau = currentState.toggleToken(coordChoisie, Team.WHITE, org.example.model.tokens.Ring.class);
                anneauxBlancsPlaces++;
                System.out.println("✓ Vous avez placé un anneau BLANC (" + anneauxBlancsPlaces + "/" + anneauxMax + ").\n");

                IState etatFinal = new State(etatAvecAnneau.board(), Team.BLACK, etatAvecAnneau.lines(), ((State)etatAvecAnneau).getMode());
                model.setCurrentState(etatFinal);

            } else {
                System.out.println("John réfléchit...");

                try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

                Map<Coordinate, Token> board = currentState.board();
                List<Coordinate> casesLibres = new ArrayList<>();

                for (Map.Entry<Coordinate, Token> entry : board.entrySet()) {
                    if (entry.getValue() == null) {
                        casesLibres.add(entry.getKey());
                    }
                }

                if (casesLibres.isEmpty()) {
                    System.out.println("Plus de place disponible !");
                    break;
                }

                Collections.shuffle(casesLibres);
                coordChoisie = casesLibres.get(0);

                IState etatAvecAnneau = currentState.toggleToken(coordChoisie, Team.BLACK, org.example.model.tokens.Ring.class); //
                anneauxNoirsPlaces++;

                iut.sae.Point pt2D = coordChoisie.to2DCoordinate();
                System.out.println("John place un anneau NOIR en ligne " + pt2D.x() + ", colonne " + pt2D.y() + " (" + anneauxNoirsPlaces + "/" + anneauxMax + ").\n");

                IState etatFinal = new State(etatAvecAnneau.board(), Team.WHITE, etatAvecAnneau.lines(), ((State)etatAvecAnneau).getMode());
                model.setCurrentState(etatFinal);
            }
        }

        CUI.afficherPlateau(model);
        System.out.println("\n=================== FIN DE LA PHASE DE PLACEMENT ===================\n");
        return model;
    }
}
