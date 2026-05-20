package org.example.ia;

import iut.sae.Coordinate;
import org.example.model.Team;
import org.example.model.actions.Action;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.state.IState;
import org.example.model.tokens.Pawn;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class John implements AI{

    private static final int DEPTH        = 5;
    private static final int WIN_SCORE    = 100_000;
    private static final int RING_SCORE   = 1_000;
    private static final int LINE4_SCORE  = 50;
    private static final double MOB_SCORE = 0.5;

    private final Team iaTeam;

    public John(Team iaTeam) {
        this.iaTeam = iaTeam;
    }

    // renvoie le meilleur coup

    @Override
    public Action chooseMove(IState state) {
        Node root = new Node(state, null, null);
        Node best = minimax(root, DEPTH, Integer.MIN_VALUE, Integer.MAX_VALUE, true);

        Node cursor = best;
        while (cursor.getParent() != null && cursor.getParent().getParent() != null) {
            cursor = cursor.getParent();
        }
        return cursor.getAction();
    }

    // minimax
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

    // Géné des noeuds fils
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

    // evaluation heuristique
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

    private int countRings(IState state, Team team) {
        List<Coordinate> rings = state.rings().get(team);
        return rings == null ? 0 : rings.size();
    }

    private int countMoves(IState state, Team team) {
        List<Coordinate> rings = state.rings().get(team);
        if (rings == null) return 0;
        int total = 0;
        for (Coordinate ring : rings) {
            total += state.availableMoves(ring).size();
        }
        return total;
    }

    private int countLines4(IState state, Team team) {
        int count = 0;
        Map<Coordinate, ?> board = state.board();
        // Pour chaque pion de l'équipe, on vérifie si 4 sont alignés
        for (Map.Entry<Coordinate, ?> entry : board.entrySet()) {
            if (entry.getValue() instanceof Pawn p && p.getTeam() == team) {
                // compter via availableMoves n'est pas dispo
                // laisser à 0, à implémenter avec toDir
            }
        }
        return count;
    }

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
