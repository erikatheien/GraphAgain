package edu.umn.d.cs2511.finalgraphproject;

import org.junit.Test;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.LinkedList;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class UnitTests {

    private Graph testGraph;

    public UnitTests(){
        testGraph = new Graph();
    }
    //passes
    @Test
    public void testBreadthVisits() {
        Vertex vertexA = new Vertex("A");
        Vertex vertexB = new Vertex("B");
        Vertex vertexC = new Vertex("C");

        testGraph.addVertex(vertexA);
        testGraph.addVertex(vertexB);
        testGraph.addVertex(vertexC);

        testGraph.addEdge(vertexA, vertexB, 1.0f);
        testGraph.addEdge(vertexA, vertexC, 2.0f);
        testGraph.addEdge(vertexB, vertexC, 3.0f);

        // Create an instance of GraphTraversal
        GraphTraversal graphTraversal = new GraphTraversal(testGraph);
        graphTraversal.breadthFirstTraversal(vertexA);

        // Assert the expected order of traversal
        assertTrue(vertexA.getVisitStatus());
        assertTrue(vertexB.getVisitStatus());
        assertTrue(vertexC.getVisitStatus());
    }

    //also passes
    @Test
    public void testBreadthORDER() {
        Vertex vertexA = new Vertex("A");
        Vertex vertexB = new Vertex("B");
        Vertex vertexC = new Vertex("C");
        Vertex vertexD = new Vertex("D");

        testGraph.addVertex(vertexA);
        testGraph.addVertex(vertexB);
        testGraph.addVertex(vertexC);
        testGraph.addVertex(vertexD);

        testGraph.addEdge(vertexA, vertexB, 1.0f);
        testGraph.addEdge(vertexA, vertexC, 2.0f);
        testGraph.addEdge(vertexB, vertexC, 3.0f);
        testGraph.addEdge(vertexB, vertexD, 4.0f);

        // Create an instance of GraphTraversal
        GraphTraversal graphTraversal = new GraphTraversal(testGraph);
        graphTraversal.breadthFirstTraversal(vertexA);

        LinkedList<Vertex> visitOrder = graphTraversal.vertexOrdering();

        assertEquals("A", visitOrder.get(0).getLabel());
        assertEquals("B", visitOrder.get(1).getLabel());
        assertEquals("C", visitOrder.get(2).getLabel());
        assertEquals("D", visitOrder.get(3).getLabel());
    }

    @Test
    public void testDijkstrasTraversal() {
        Vertex vertexA = new Vertex("A");
        Vertex vertexB = new Vertex("B");
        Vertex vertexC = new Vertex("C");
        Vertex vertexD = new Vertex("D");

        testGraph.addVertex(vertexA);
        testGraph.addVertex(vertexB);
        testGraph.addVertex(vertexC);
        testGraph.addVertex(vertexD);

        testGraph.addEdge(vertexA, vertexB, 1.0f);
        testGraph.addEdge(vertexB, vertexC, 2.0f);
        testGraph.addEdge(vertexC, vertexD, 1.0f);

        testGraph.addEdge(vertexB, vertexD, 5.0f);
        testGraph.addEdge(vertexA, vertexC, 4.0f);
        testGraph.addEdge(vertexA, vertexD, 8.0f);

        Vertex sourceVertex = new Vertex("A");

        // Set traversal
        GraphTraversal graphTraversal = new GraphTraversal(testGraph);
        graphTraversal.dijkstrasTraversal(testGraph, sourceVertex);

        LinkedList<Vertex> traversalOrder = graphTraversal.vertexOrdering();
        LinkedList<Vertex> expectedOrder = new LinkedList<>(Arrays.asList(vertexA, vertexB, vertexC, vertexD));

        assertEquals("Unexpected order!", expectedOrder, traversalOrder);

        System.out.println(testGraph);

    }

    @Test
    public void testingMakingAGraphFromMazeDescription() {
        GraphAppManager graphCreator = new GraphAppManager();

        Graph graph = graphCreator.makeGraphFromMazeDescription();

        //testing the amount of vertices and edges for connecting vertices
        assertEquals(9, graph.getNumVertices());
        assertEquals(16, graph.getNumEdges());

    }

    //sample graph
    private Graph createSampleGraph() {
        Graph graph = new Graph();

        Vertex vertexA = new Vertex("A");
        Vertex vertexB = new Vertex("B");
        Vertex vertexC = new Vertex("C");

        graph.addVertex(vertexA);
        graph.addVertex(vertexB);
        graph.addVertex(vertexC);

        graph.addEdge(vertexA, vertexB, 1.0f);
        graph.addEdge(vertexA, vertexC, 2.0f);
        graph.addEdge(vertexB, vertexC, 3.0f);

        return graph;
    }
}