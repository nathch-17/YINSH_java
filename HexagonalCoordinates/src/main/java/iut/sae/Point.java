package iut.sae;

public record Point(int x, int y) {
    /**
     * representation visuelle d'un point en x y
     * @return
     */
    @Override
    public String toString() {
        return "["+x+";"+y+"]";
    }
}
