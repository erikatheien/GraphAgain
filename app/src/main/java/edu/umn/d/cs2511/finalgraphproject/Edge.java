package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;

public class Edge {
    private final Vertex src;
    private final Vertex dst;
    private final float weight;
    public static final float DEFAULT_WEIGHT = 1.0f;
    //private boolean visited;

    public Edge(Vertex source, Vertex destination, float weight) {
        if (source == null || destination == null) {
            throw new IllegalArgumentException("Cannot be null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        this.src = source;
        this.dst = destination;
        this.weight = weight;

    }

    public Edge(Vertex source, Vertex destination) {
        this(source, destination, DEFAULT_WEIGHT);
    }

    public Vertex getSource() {
        return src;
    }

    public Vertex getDestination() {
        return dst;
    }

    public float getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return src + " --(" + weight + ")--> " + dst;
    }

    public Vertex getNeighborVertex(Vertex v) {
        if (v.equals(src)) {
            return dst;
        } else if (v.equals(dst)) {
            return src;
        } else {
            // Handle the case where the provided vertex is not part of the edge
            return null;
        }
    }

}
