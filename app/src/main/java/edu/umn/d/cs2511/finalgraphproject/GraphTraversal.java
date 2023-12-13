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
    public static void breadthFirstTraversal(Vertex startVertex) {
        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        queue.add(startVertex);
        visited.add(startVertex);

        while (!queue.isEmpty()) {
            Vertex currentVertex = queue.poll();
            System.out.println("Visited: " + currentVertex.getLabel());

            for (Edge edge : currentVertex.getAdjacencyList()) {
                Vertex neighbor = edge.getNeighborVertex(currentVertex);

                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                }
            }
        }
    }

    public static void dijkstrasTraversal(Graph graph, Vertex source) {
        // Initialize distances to all vertices
        Map<Vertex, Float> distances = new HashMap<>();
        PriorityQueue<Vertex> priorityQueue = new PriorityQueue<>(Comparator.comparing(distances::get));

        // Set distance of source to 0.0
        distances.put(source, 0.0f);

        // Initialize distances to Infinity for all other vertices
        for (Vertex vertex : graph.getVertices()) {
            if (!vertex.equals(source)) {
                distances.put(vertex, Float.POSITIVE_INFINITY);
            }
            priorityQueue.add(vertex);
        }

        while (!priorityQueue.isEmpty()) {
            Vertex u = priorityQueue.poll();
            u.setVisitStatus(true);

            for (Edge edge : graph.getEdges(u)) {
                Vertex v = edge.getDestination();

                if (priorityQueue.contains(v)) {
                    float alternateDistToV = distances.get(u) + edge.getWeight();

                    if (alternateDistToV < distances.get(v)) {
                        distances.put(v, alternateDistToV);

                        // Update priority queue by removing and adding the vertex
                        priorityQueue.remove(v);
                        priorityQueue.add(v);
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


