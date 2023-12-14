package edu.umn.d.cs2511.finalgraphproject;

import org.junit.Test;

import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Map;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {

    private Graph testGraph;

    public ExampleUnitTest(){
        testGraph = new Graph();
    }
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
    @Test
    public void testBreadthFirstTraversal2() {
        // Create a sample graph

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

        // Test the order
        LinkedList<Vertex> traversalOrder = graphTraversal.vertexOrdering();

        // Define the expected order
        LinkedList<Vertex> expectedOrder = new LinkedList<>(Arrays.asList(vertexA, vertexB, vertexC, vertexD));

        // Assert the order of visitation
        assertEquals(expectedOrder, traversalOrder);

//        Vertex sourceVertex = new Vertex("A");
//
//        //set traversal
//        GraphTraversal graphTraversal = new GraphTraversal(testGraph);
//        graphTraversal.dijkstrasTraversal(testGraph, sourceVertex);
//
//        //test the ORDERRR
//        Map<Vertex, Float> distances = GraphTraversal.getDistances();
//
//
//        //get me distance between vertices to match whats on paper
//        // Assert the order of visitation
//        assertEquals(sourceVertex, distances.keySet().toArray()[0]);  // Source vertex should be the first visited
//        assertEquals(new Vertex("B"), distances.keySet().toArray()[1]);  //Vertex B should be 2nd visited
//        assertEquals(new Vertex("C"), distances.keySet().toArray()[2]);  //Vertex C should be 3rd visited
//        assertEquals(new Vertex("D"), distances.keySet().toArray()[3]);  //Vertex D should be 4th visited I THINKKKK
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

    private Vertex getStartVertex() {
        return new Vertex("A");
    }
}