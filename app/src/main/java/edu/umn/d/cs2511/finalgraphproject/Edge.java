package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;

public class Edge {
    private static Vertex src = null;
    private final Vertex dst;
    //private boolean visited;
    private final float weight;

    public Edge(Vertex source, Vertex destination, float weight) {
        if (source == null || destination == null) {
            throw new IllegalArgumentException("Cannot be null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be NEGATIVEEE");
        }
        this.src = source;
        this.dst = destination;
        this.weight = weight;
    }

    public static Vertex getSource() {
        return src;
    }

    public Vertex getDestination() {
        return dst;
    }

    public Float getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return src + " --(" + dst + ")";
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
