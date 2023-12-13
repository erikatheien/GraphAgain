package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;

public class Edge {
    private final Vertex src;
    private final Vertex dst;
    //private boolean visited;

    public Edge(Vertex source, Vertex destination) {
        if (source == null || destination == null) {
            throw new IllegalArgumentException("Cannot be null");
        }
        this.src = source;
        this.dst = destination;
    }

    public Vertex getSource() {
        return src;
    }

    public Vertex getDestination() {
        return dst;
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

    public Float getWeight() {
    }
}
