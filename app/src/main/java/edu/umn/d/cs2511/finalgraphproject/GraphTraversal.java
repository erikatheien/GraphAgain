package edu.umn.d.cs2511.finalgraphproject;

import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.HashMap;
import java.util.Set;

public class GraphTraversal {

    private static Map<Vertex, Float> distances;
    private Graph graph;
    private LinkedList<Vertex> visitOrder;

    GraphTraversal(Graph g) {
        graph = g;
        visitOrder = new LinkedList<>();
    }

    //uses queue!
    //passes at least I have one that passes
    /**
     * breadthFirstTraversal algorithm
     *
     * visits each neighbor of current vertex before moving on, visits each vertex
     *
     * @param v vertex being traversed
     */
    public void breadthFirstTraversal (Vertex v) {

        Queue<Vertex> q = new LinkedList<>();
        q.add(v);

        while (!q.isEmpty()) {

            Vertex next = q.remove();

            if (!next.getVisitStatus()) {
                next.setVisitStatus(true);
                visitOrder.add(next);

                LinkedList<Edge> neighborList = graph.getNeighbors(next);

                for (Edge e : neighborList) {
                    Vertex neighborVertex = e.getNeighborVertex(next);
                    if (!neighborVertex.getVisitStatus()) {
                        q.add(neighborVertex);
                    }
                }
            }

        }
    }

    /**
     * keeps track of the vertex order... in other words the traversal order
     */
    public LinkedList<Vertex> vertexOrdering() {
        return new LinkedList<>(visitOrder);
    }


    //does not pass :(
    /**
     * dijkstrasTraversal traversal algorithm
     *
     * finds the fastest route through a graph by using weights
     *
     * @param graph the graph...to be traversed
     * @param source the starting node/vertex for the traversal
     */
    public void dijkstrasTraversal(Graph graph, Vertex source) {
        Map<Vertex, Float> distances = new HashMap<>();
        PriorityQueue<Vertex> priorityQueue = new PriorityQueue<>(Comparator.comparing(distances::get));

        //set first vertex/source to 0
        distances.put(source, 0.0f);

        for (Vertex vertex: graph.getVertices()) {
            if (!vertex.equals(source)) {
                distances.put(vertex, Float.POSITIVE_INFINITY);
            }
            priorityQueue.add(vertex);
        }

        while (!priorityQueue.isEmpty()) {
            Vertex u = priorityQueue.poll();
            //u.setVisitStatus(true);

            for (Edge edge : graph.getEdges(u)) {
                Vertex v = edge.getDestination();

                if (priorityQueue.contains(v)) {
                    float alternateDistToV = distances.get(u) + edge.getWeight();

                    if (alternateDistToV < distances.get(v)) {
                        distances.put(v, alternateDistToV);

                        priorityQueue.remove(v);
                        priorityQueue.add(v);
                        distances.clear();
                    }
                }
            }
        }
    }



//    public static LinkedList<Vertex> dijkstrasTraversal (Graph graph, Vertex startVertex, Vertex endVertex) {
//        LinkedList<Vertex> shortestPath = new LinkedList<>();
//        Map<Vertex, Float> distances = new HashMap<>();
//        PriorityQueue<Vertex> priorityQueue = new PriorityQueue<>(Comparator.comparing(distances::get));
//
//        // Initialize distances
//        for (Vertex vertex : graph.getVertices()) {
//            distances.put(vertex, Float.POSITIVE_INFINITY);
//        }
//        distances.put(startVertex, 0.0f);
//
//        priorityQueue.add(startVertex);
//
//        while (!priorityQueue.isEmpty()) {
//            Vertex currentVertex = priorityQueue.poll();
//
//            for (Edge edge : currentVertex.getAdjacencyList()) {
//                Vertex neighbor = edge.getNeighborVertex(currentVertex);
//                float newDistance = distances.get(currentVertex) + 1f;
//
//                if (newDistance < distances.get(neighbor)) {
//                    distances.put(neighbor, newDistance);
//                    priorityQueue.add(neighbor);
//                }
//            }
//        }
//
//        // Reconstruct the shortest path
//        Vertex current = endVertex;
//        while (current != null) {
//            shortestPath.addFirst(current);
//            current = distances.get(current) != 0 ? current : null;
//        }
//
//        return shortestPath;
//    }
}


