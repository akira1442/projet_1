package pkt.projet_1.src.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkt.projet_1.src.agent.AgentReproduce;
import pkt.projet_1.src.phys.Position;

/**
 * Unit tests for the {@code Position} class (and any classes that depend on it
 * in the {@code phys} package such as {@code World}).
 */
public class PosicionTest {

    private Position pos;

    @BeforeEach
    public void setUp() {
        // A fresh position at (0,0) for every test.
        pos = new Position(0, 0);
    }

    /** Checks that the immutable getters return the stored values. */
    @Test
    public void getXReturnsStoredValue() {
        assertEquals(0, pos.x());
    }

    @Test
    public void getYReturnsStoredValue() {
        assertEquals(0, pos.y());
    }

    /** Adds 5 to x and -3 to y and checks the result. */
    @Test
    public void mutableMutatorChangesValues() {
        // The Position class is assumed mutable via setX/setY.
        pos.x(12);
        pos.y(-7);

        assertEquals(12, pos.x());
        assertEquals(-7, pos.y());
    }

    /** Tests the static factory method (if you have one). */
    @Test
    public void factoryCreatesZeroPosition() {
        Position fromFactory = Position.of(0, 0);
        assertEquals(0, fromFactory.x());
        assertEquals(0, fromFactory.y());
    }
}