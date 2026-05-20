package org.example.ia;

import enumeration.Direction;
import enumeration.Mode;
import iut.sae.Coordinate;
import org.example.model.Team;
import org.example.model.actions.Action;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.state.IState;
import org.example.model.state.State;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Token;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class John implements AI{

    private static final int DEPTH        = 4;
    private static final int WIN_SCORE    = 100_000;
    private static final int RING_SCORE   = 1_000;
    private static final int LINE4_SCORE  = 50;
    private static final double MOB_SCORE = 0.5;

    private final Team iaTeam;

    /**
     * définir le team du bot
     * @param iaTeam nom de la team du bot
     */
    public John(Team iaTeam) {
        this.iaTeam = iaTeam;
    }


    /**
     * Renvoie le meilleur coup
     * @param state état actuel de la grille
     * @return le mouvement choisi
     */
    @Override
    public Action chooseMove(State state) {
        Node root = new Node(state, null, null);
        Node best = minimax(root, DEPTH, Integer.MIN_VALUE, Integer.MAX_VALUE, true);

        Node cursor = best;
        while (cursor.getParent() != null && cursor.getParent().getParent() != null) {
            cursor = cursor.getParent();
        }
        return cursor.getAction();
    }

    /**
     * methode minmax de recherche
     * @param node noeud
     * @param depth profondeur
     * @param alpha alpha
     * @param beta beta
     * @param isMax maximum
     * @return le meilleur nœud
     */
    private Node minimax(Node node, int depth, int alpha, int beta, boolean isMax) {
        IState state = node.getState();

        if (depth == 0 || state.winner() != null || isDrawn(state)) {
            return node;
        }

        List<Node> children = generateChildren(node, isMax ? iaTeam : iaTeam.other());

        if (children.isEmpty()) return node; // match nul

        Node bestNode = null;
        int  bestScore = isMax ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Node child : children) {
            Node result = minimax(child, depth - 1, alpha, beta, !isMax);
            int  score  = evaluate(result.getState());

            if (isMax) {
                if (score > bestScore) { bestScore = score; bestNode = child; }
                alpha = Math.max(alpha, score);
            } else {
                if (score < bestScore) { bestScore = score; bestNode = child; }
                beta = Math.min(beta, score);
            }

            if (alpha >= beta) break;
        }

        return bestNode != null ? bestNode : children.get(0);
    }

    /**
     * Génération de l'arbre de recherche
     * @param parent parent
     * @param currentTeam nom de la team
     * @return liste de nœud
     */
    private List<Node> generateChildren(Node parent, Team currentTeam) {
        IState state    = parent.getState();
        List<Node> children = new ArrayList<>();

        if (!state.lines().isEmpty()) {
            Set<Coordinate> line = state.lines().get(0);
            List<Coordinate> rings = state.rings().get(currentTeam);
            if (rings == null) return children;

            for (Coordinate ring : rings) {
                RemoveLine action = new RemoveLine(line, ring);
                try {
                    IState next = state.removeLine(action);
                    children.add(new Node(next, parent, action));
                } catch (Exception ignored) {}
            }
            return children;
        }

        List<Coordinate> myRings = state.rings().get(currentTeam);
        if (myRings == null) return children;

        for (Coordinate from : myRings) {
            Set<Coordinate> targets = state.availableMoves(from);
            for (Coordinate to : targets) {
                Move action = new Move(from, to);
                try {
                    IState next = state.move(action);
                    children.add(new Node(next, parent, action));
                } catch (Exception ignored) {}
            }
        }

        return children;
    }

    /**
     * Évaluation heuristique
     * @param state état actuel de la grille de jeu
     * @return score
     */
    private int evaluate(IState state) {
        Team winner = state.winner();
        if (winner == iaTeam)        return  WIN_SCORE;
        if (winner == iaTeam.other()) return -WIN_SCORE;

        int score = 0;

        int myRingsLeft  = countRings(state, iaTeam);
        int advRingsLeft = countRings(state, iaTeam.other());
        score += (5 - myRingsLeft)  * RING_SCORE;
        score -= (5 - advRingsLeft) * RING_SCORE;

        score += countLines4(state, iaTeam)        * LINE4_SCORE;
        score -= countLines4(state, iaTeam.other()) * LINE4_SCORE;

        int myMoves  = countMoves(state, iaTeam);
        int advMoves = countMoves(state, iaTeam.other());
        score += (int) ((myMoves - advMoves) * MOB_SCORE);

        return score;
    }

    /**
     * Compte les anneaux
     * @param state état actuel de la grille de jeu
     * @param team nom de la team
     * @return nombre d'anneaux
     */
    private int countRings(IState state, Team team) {
        List<Coordinate> rings = state.rings().get(team);
        return rings == null ? 0 : rings.size();
    }

    /**
     * Compte les mouvements
     * @param state état actuel de la grille de jeu
     * @param team nom de la team
     * @return nombre de mouvements
     */
    private int countMoves(IState state, Team team) {
        List<Coordinate> rings = state.rings().get(team);
        if (rings == null) return 0;
        int total = 0;
        for (Coordinate ring : rings) {
            total += state.availableMoves(ring).size();
        }
        return total;
    }

    /**
     * Regarde les lignes de 4 présente
     * @param state état actuel de la grille de jeu
     * @param team nom de la team
     * @return nombre de lignes
     */
    private int countLines4(IState state, Team team) {
        int count = 0;

        Mode mode = Mode.POINTY;
        if (state instanceof State) {
            mode = ((State) state).getMode();
        }

        Map<Coordinate, Token> board = state.board();

        Direction[][] axes = {
                { Direction.NO, Direction.SE },
                { Direction.NE, Direction.SO },
                { Direction.N,  Direction.S  }
        };

        for (Map.Entry<Coordinate, Token> entry : board.entrySet()) {

            if (!(entry.getValue() instanceof Pawn p) || p.getTeam() != team) continue;

            Coordinate coord = entry.getKey();

            for (Direction[] axis : axes) {
                Direction back    = axis[0];
                Direction forward = axis[1];

                Coordinate prev  = coord.toDir(mode, back);
                Token      prevT = board.get(prev);
                if (prevT instanceof Pawn pp && pp.getTeam() == team) continue;

                int len = 1;
                Coordinate cur = coord.toDir(mode, forward);
                while (board.containsKey(cur)) {
                    Token t = board.get(cur);
                    if (!(t instanceof Pawn pt) || pt.getTeam() != team) break;
                    len++;
                    cur = cur.toDir(mode, forward);
                }

                if (len == 4) count++;
            }
        }

        return count;
    }

    /**
     * Est désiner
     * @param state état actuel de la grille de jeu
     * @return vrai ou faux
     */
    private boolean isDrawn(IState state) {
        Team turn = state.turn();
        List<Coordinate> rings = state.rings().get(turn);
        if (rings == null || rings.isEmpty()) return true;
        for (Coordinate ring : rings) {
            if (!state.availableMoves(ring).isEmpty()) return false;
        }
        return true;
    }
}
