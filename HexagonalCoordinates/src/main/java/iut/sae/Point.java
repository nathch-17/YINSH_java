package iut.sae;

public record Point(int x, int y) {
    /**
     * Representation visuelle d'un point en x y
     * @return un texte
     */
    @Override
    public String toString() {
        return "["+x+";"+y+"]";
    }
}
