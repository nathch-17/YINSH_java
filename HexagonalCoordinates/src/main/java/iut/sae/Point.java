<<<<<<< HEAD
public record Point(int x,int y) {
=======
package iut.sae;

public record Point(int x, int y) {
>>>>>>> Othello
    @Override
    public String toString() {
        return "["+x+";"+y+"]";
    }
}
