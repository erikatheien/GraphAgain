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
    public static LinkedList<Vertex> breadthFirstTraversal(Graph graph, Vertex startVertex) {
        LinkedList<Vertex> traversalResult = new LinkedList<>();
        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        queue.add(startVertex);
        visited.add(startVertex);

        while (!queue.isEmpty()) {
            Vertex currentVertex = queue.poll();
            traversalResult.add(currentVertex);

            for (Edge edge : currentVertex.getAdjacencyList()) {
                Vertex neighbor = edge.getNeighborVertex(currentVertex);
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                }
            }
        }
        return traversalResult;
    }

    public static Map<Vertex, Float> dijkstrasTraversal (Graph graph, Vertex source) {
        Map<Vertex, Float> distances = new HashMap<>();
        PriorityQueue<Vertex> priorityQueue = new PriorityQueue<>(Comparator.comparing(distances::get));

        // Initialize distances
        for (Vertex vertex : graph.getVertices()) {
            distances.put(vertex, Float.POSITIVE_INFINITY);
        }
        distances.put(source, 0.0f);

        priorityQueue.add(source);

        while (!priorityQueue.isEmpty()) {
            Vertex currentVertex = priorityQueue.poll();

            for (Edge edge : currentVertex.getAdjacencyList()) {
                Vertex neighbor = edge.getNeighborVertex(currentVertex);
                float newDistance = distances.get(currentVertex) + edge.getWeight();

                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    priorityQueue.add(neighbor);
                }
            }
        }

        return distances;
    }
}


