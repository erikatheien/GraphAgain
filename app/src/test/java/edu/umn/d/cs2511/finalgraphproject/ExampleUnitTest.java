package edu.umn.d.cs2511.finalgraphproject;

import org.junit.Test;

import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.LinkedList;
import java.util.Map;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void testBreadthFirstTraversal() {
        // Create a sample graph
        Graph graph = createSampleGraph();

        // Choose a starting vertex
        Vertex startVertex = getStartVertex();

        // Redirect System.out for testing
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Perform breadth-first traversal
        GraphTraversal.breadthFirstTraversal(startVertex);

        // Restore normal System.out
        System.setOut(System.out);

        // Check if the output matches the expected result
        assertEquals("Visited: A\nVisited: B\nVisited: C\n", outContent.toString());
    }

    @Test
    public void testDijkstrasTraversal() {
        // Create a sample graph
        Graph graph = createSampleGraph();

        // Choose a starting vertex
        Vertex startVertex = getStartVertex();

        // Perform Dijkstra's traversal
        GraphTraversal.dijkstrasTraversal(graph, startVertex);

        // Perform assertions based on the expected behavior of Dijkstra's algorithm
        assertEquals(true, graph.getVertices().stream().allMatch(Vertex::getVisitStatus));

        // Add more assertions as needed based on the expected behavior of your algorithm
    }

    // Utility methods to create a sample graph and get a start vertex
    private Graph createSampleGraph() {
        Graph graph = new Graph();



        return graph;
    }

    private Vertex getStartVertex() {
        return new Vertex("A");
    }
}