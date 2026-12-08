package pkt.projet_1.src.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkt.projet_1.src.agent.Agent;
import pkt.projet_1.src.agent.AgentDeplacement;
import pkt.projet_1.src.phys.Position;

/**
 * Unit tests that verify the behaviour of every class in the {@code agent} package.
 */
public class AgentTest {

    private Agent agent;

    @BeforeEach
    public void setUp() {
        // Create a new agent for each test – keeps the state pure.
        agent = new Agent();
    }

    /** Checks that a newly created Agent is positioned at the origin. */
    @Test
    public void constructorPlacesAgentAtOrigin() {
        Position p = agent.getPosition();          // <-- method you expose in Agent.java
        assertEquals(0, p.x(), "x should be 0 after construction");
        assertEquals(0, p.y(), "y should be 0 after construction");
    }

    /** Moves the agent and checks that its position is updated accordingly. */
    @Test
    public void moveUpdatesPosition() {
        // Suppose AgentDeplacement provides a method to give new coordinates:
        Position target = agent.getPosition();
        target.x(agent.getPosition().x() + 10);
        target.y(agent.getPosition().y() + 5);

        // The concrete subclass updates its own position via the delegate.
        AgentDeplacement agentDc = (AgentDeplacement) agent;
        Position afterMove = agentDc.getWorld().getPosition(agent); // world‑level get
        assertEquals(target.x(), afterMove.x());
        assertEquals(target.y(), afterMove.y());

        // If you prefer, directly call the delegate method:
        agent.moveTo(new Position(10, 5));
        Position pos = ((AgentDeplacement) agent).getPosition();
        assertEquals(10, pos.x());
        assertEquals(5, pos.y());
    }

    /** Verifies that the Agent implements its abstract interface. */
    @Test
    public void implementsInterface() {
        // If there is an abstract method you want to test:
        Position p = agent.getPosition();
        assertNotNull(p);
    }
}