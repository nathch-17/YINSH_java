package org.example.model.state;

import enumeration.Direction;
import enumeration.Mode;
import iut.sae.Coordinate;
import iut.sae.CoordinateCube;
import org.example.model.actions.Move;
import org.example.model.actions.RemoveLine;
import org.example.model.tokens.Pawn;
import org.example.model.tokens.Token;
import org.example.model.Team;

import java.util.*;

public interface IState {
    IState move(Move move);

    IState removeLine(RemoveLine removeLine);

    Set<Coordinate> availableMoves(Coordinate from);

    Map<Coordinate, Token> board();

    Map<Team, List<Coordinate>> rings();

    List<Set<Coordinate>> lines();

    Team turn();

    List<Coordinate> pawns(Team team);

    Team winner();

    IState removeToken(Coordinate c);
    IState toggleToken(Coordinate position, Team team, Class<?> token);

    /**
     * Obtenir les coordonnées sur le qu'elle se trouve des pions
     * @param board liste des coordonnées et du token associé
     * @return liste des coordonnées des pions
     */
    static List<Set<Coordinate>> getPawnsLines(Map<Coordinate, Token> board) {
        List<Set<Coordinate>>listeDepart = new ArrayList<>();//Liste vide de résultat
        if(board == null || board.isEmpty()) return listeDepart;
        Iterator<Coordinate> it = board.keySet().iterator();
        Coordinate first = it.next();
        Mode mode;
        Direction[] directions;
        if(first instanceof CoordinateCube){
            mode = Mode.FLAT;
        }else{
            mode = Mode.POINTY;
        }

        if (mode == Mode.FLAT){
            directions = new Direction[]{Direction.N,Direction.NE, Direction.SE};
        }else{
            directions = new Direction[]{Direction.NE,Direction.E,Direction.SE};
        }
        for(Coordinate c : board.keySet()){
            if (board.get(c) instanceof Pawn){
                for(Direction d : directions ){
                    Coordinate current = c;
                    boolean valid = true;
                    Team startTeam =((Pawn) board.get(c)).getTeam();
                    Coordinate before = c.toDir(mode,d.opposite());
                    if(board.containsKey(before) && board.get(before) instanceof Pawn p && p.getTeam()== startTeam){
                        continue;
                    }
                    Set<Coordinate> line = new HashSet<>();
                    line.add(c);

                    for(int i = 0; i<4;i++){
                        current = current.toDir(mode, d);

                        if(board.containsKey(current) && board.get(current) instanceof Pawn p && p.getTeam()== startTeam){ //Verifie d'abord si elle existe dans la map puis Si la case courante est un pion de la meme equipe que celui de depart
                            line.add(current); // on l'ajoute a notre line
                        }else{
                            valid = false;
                            break;
                        }
                    }

                    if(valid){
                        listeDepart.add(line);
                    }
                }
            }


        }
        return listeDepart;
    }
}
