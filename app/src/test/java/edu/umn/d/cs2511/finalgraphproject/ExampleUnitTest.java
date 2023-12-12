package edu.umn.d.cs2511.finalgraphproject;

import org.junit.Test;

import static org.junit.Assert.*;

import java.util.LinkedList;
import java.util.Map;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void addition_isCorrect() {
        assertEquals(4, 2 + 2);
    }
    //more tests here!
    @Test
    public void testBreadthFirstTraversal() {
        Graph graph = createSampleGraph();

        Vertex startVertex = new Vertex("A");

        LinkedList<Vertex> traversalResult = GraphTraversal.breadthFirstTraversal(graph, startVertex);

        assertEquals("A", traversalResult.get(0).getLabel());
        assertEquals("B", traversalResult.get(1).getLabel());
        assertEquals("C", traversalResult.get(2).getLabel());
    }

    @Test
    public void testDijkstrasTraversal() {
        Graph graph = createSampleGraph();
        Vertex sourceVertex = new Vertex("A");

        Map<Vertex, Float> distances = GraphTraversal.dijkstrasTraversal(graph, sourceVertex);

        assertEquals(0.0f, (float) distances.get(sourceVertex));
    }

    private Graph createSampleGraph() {
        Graph graph = new Graph();
        Vertex vertexA = new Vertex("A");
        Vertex vertexB = new Vertex("B");
        Vertex vertexC = new Vertex("C");
        // Add more vertices and edges based on your graph structure
        graph.addVertex(vertexA);
        graph.addVertex(vertexB);
        graph.addVertex(vertexC);
        graph.addEdge(vertexA, vertexB);
        graph.addEdge(vertexB, vertexC);
        // Add more edges as needed
        return graph;
    }
}

class GraphTraversalTest {
    @Test
    void testBreadthFirstTraversal() {
        Graph graph = createSampleGraph();
        
        Vertex startVertex = new Vertex("A");

        LinkedList<Vertex> traversalResult = GraphTraversal.breadthFirstTraversal(graph, startVertex);

        assertEquals("A", traversalResult.get(0).getLabel());
        assertEquals("B", traversalResult.get(1).getLabel());
        assertEquals("C", traversalResult.get(2).getLabel());
    }

    @Test
    void testDijkstrasTraversal() {
        Graph graph = createSampleGraph();
        Vertex sourceVertex = new Vertex("A");

        Map<Vertex, Float> distances = GraphTraversal.dijkstrasTraversal(graph, sourceVertex);

        assertEquals(0.0f, (float) distances.get(sourceVertex));
    }

    private Graph createSampleGraph() {
        Graph graph = new Graph();
        Vertex vertexA = new Vertex("A");
        Vertex vertexB = new Vertex("B");
        Vertex vertexC = new Vertex("C");
        // Add more vertices and edges based on your graph structure
        graph.addVertex(vertexA);
        graph.addVertex(vertexB);
        graph.addVertex(vertexC);
        graph.addEdge(vertexA, vertexB);
        graph.addEdge(vertexB, vertexC);
        // Add more edges as needed
        return graph;
    }
}