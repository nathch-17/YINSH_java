package org.example.model.actions;

import iut.sae.Coordinate;
import iut.sae.CoordinateDoubled;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de RemoveLine")
class RemoveLineTest {

    private Set<Coordinate> line;
    private CoordinateDoubled ring;
    private RemoveLine removeLine;

    @BeforeEach
    void setUp() {
        line = new HashSet<>();
        line.add(new CoordinateDoubled(0, 0));
        line.add(new CoordinateDoubled(1, 0));
        line.add(new CoordinateDoubled(2, 0));

        ring = new CoordinateDoubled(3, 0);
        removeLine = new RemoveLine(line, ring);
    }

    // ───────────────────────────────────────────────
    // Constructeur
    // ───────────────────────────────────────────────

    @Test
    @DisplayName("Le constructeur initialise correctement la ligne")
    void constructor_shouldInitializeLine() {
        assertNotNull(removeLine.getLine());
        assertEquals(line, removeLine.getLine());
    }

    @Test
    @DisplayName("Le constructeur initialise correctement le ring")
    void constructor_shouldInitializeRing() {
        assertNotNull(removeLine.getRing());
        assertEquals(ring, removeLine.getRing());
    }

    @Test
    @DisplayName("Le constructeur accepte une ligne vide")
    void constructor_withEmptyLine_shouldWork() {
        RemoveLine rl = new RemoveLine(new HashSet<>(), ring);
        assertNotNull(rl.getLine());
        assertTrue(rl.getLine().isEmpty());
    }

    @Test
    @DisplayName("Le constructeur accepte un ring null")
    void constructor_withNullRing_shouldWork() {
        RemoveLine rl = new RemoveLine(line, null);
        assertNull(rl.getRing());
    }

    @Test
    @DisplayName("Le constructeur accepte une ligne null")
    void constructor_withNullLine_shouldWork() {
        RemoveLine rl = new RemoveLine(null, ring);
        assertNull(rl.getLine());
    }

    // ───────────────────────────────────────────────
    // getLine / setLine
    // ───────────────────────────────────────────────

    @Test
    @DisplayName("getLine retourne bien les 3 coordonnées insérées")
    void getLine_shouldReturnAllCoordinates() {
        assertEquals(3, removeLine.getLine().size());
        assertTrue(removeLine.getLine().contains(new CoordinateDoubled(0, 0)));
        assertTrue(removeLine.getLine().contains(new CoordinateDoubled(1, 0)));
        assertTrue(removeLine.getLine().contains(new CoordinateDoubled(2, 0)));
    }

    @Test
    @DisplayName("setLine remplace correctement la ligne")
    void setLine_shouldReplaceLine() {
        Set<Coordinate> newLine = new HashSet<>();
        newLine.add(new CoordinateDoubled(5, 5));

        removeLine.setLine(newLine);

        assertEquals(newLine, removeLine.getLine());
        assertEquals(1, removeLine.getLine().size());
    }

    @Test
    @DisplayName("setLine accepte une ligne vide")
    void setLine_withEmptySet_shouldWork() {
        removeLine.setLine(new HashSet<>());
        assertNotNull(removeLine.getLine());
        assertTrue(removeLine.getLine().isEmpty());
    }

    @Test
    @DisplayName("setLine accepte null")
    void setLine_withNull_shouldSetNull() {
        removeLine.setLine(null);
        assertNull(removeLine.getLine());
    }

    @Test
    @DisplayName("setLine ne modifie pas le ring")
    void setLine_shouldNotAffectRing() {
        removeLine.setLine(new HashSet<>());
        assertEquals(ring, removeLine.getRing());
    }

    // ───────────────────────────────────────────────
    // getRing / setRing
    // ───────────────────────────────────────────────

    @Test
    @DisplayName("getRing retourne le ring passé au constructeur")
    void getRing_shouldReturnInitialRing() {
        assertEquals(new CoordinateDoubled(3, 0), removeLine.getRing());
    }

    @Test
    @DisplayName("setRing remplace correctement le ring")
    void setRing_shouldReplaceRing() {
        CoordinateDoubled newRing = new CoordinateDoubled(10, 10);
        removeLine.setRing(newRing);
        assertEquals(newRing, removeLine.getRing());
    }

    @Test
    @DisplayName("setRing accepte null")
    void setRing_withNull_shouldSetNull() {
        removeLine.setRing(null);
        assertNull(removeLine.getRing());
    }

    @Test
    @DisplayName("setRing ne modifie pas la ligne")
    void setRing_shouldNotAffectLine() {
        removeLine.setRing(new CoordinateDoubled(9, 9));
        assertEquals(line, removeLine.getLine());
    }

    // ───────────────────────────────────────────────
    // Indépendance line / ring
    // ───────────────────────────────────────────────

    @Test
    @DisplayName("getLine expose la référence interne du Set")
    void getLine_shouldBeReferenceToInternalSet() {
        Set<Coordinate> ref = removeLine.getLine();
        int sizeBefore = ref.size();

        ref.add(new CoordinateDoubled(99, 99));

        assertEquals(sizeBefore + 1, removeLine.getLine().size());
    }
}