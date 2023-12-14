package edu.umn.d.cs2511.finalgraphproject;
import java.io.LineNumberReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Graph {

    public Graph() {
        adjacencyList = new HashMap<>(1024);
    }
    public int numVertices() {
        return adjacencyList.size();
    }

    public void addVertex( Vertex v ) {
        if (!adjacencyList.containsKey( v )) { // you can query a hashmap to see if contains a key
            // add a key to the hash map with the put function, takes a key followed by a value
            adjacencyList.put(v, new LinkedList<>());
        }
    }

    public Vertex[] getVertices() {
        return adjacencyList.keySet().toArray(new Vertex[0]);
    }

    public void addEdge( Vertex srcV, Vertex dstV, float weight ) {

        // does srcV exist?
        if ( adjacencyList.containsKey(srcV) ) {
            // get the "value" or the LinkedList<Vertex> at key: srcV
            Edge edge = new Edge(srcV, dstV, weight);
            LinkedList<Edge> edgeLinkedList = adjacencyList.get(srcV);
            edgeLinkedList.add(edge);
        }
    }

    public Edge[] getEdges(Vertex v) {
        LinkedList<Edge> edgeLinkedList = adjacencyList.get(v);

        if (edgeLinkedList != null) {
            return edgeLinkedList.toArray(new Edge[0]);
        } else {
            return new Edge[0];
        }
//        for(LinkedList<Edge> edgeLinkedList : adjacencyList.values()) {
//            allEdges.addAll(edgeLinkedList);
//        }
//        return allEdges.toArray(new Edge[0]);
    }

    public int getNumEdges() {
        int edgeSum = 0;
        // range based for loops for hashmaps are different...
        // need to iterate over the entries in the hashmap..
        for (HashMap.Entry<Vertex,LinkedList<Edge>> hEntry : adjacencyList.entrySet() ) {
            edgeSum = edgeSum + hEntry.getValue().size();
        }
        return edgeSum;
    }

    // Create the adjacency list that the graph will use to to represent vertices
    // and edges
    // private ArrayList< LinkedList< Integer > > adjacencyList;

    // HashMap< Key, Value > templated container
    // We want to look up the linked list of "edges" associated with a vertex object
    //private final HashMap< Vertex, LinkedList< Vertex > > adjacencyList;

    // this is the next refactor...

    public LinkedList<Edge> getNeighbors(Vertex src) {
        return adjacencyList.getOrDefault(src, new LinkedList<>());
    }
    private final HashMap< Vertex, LinkedList< Edge > > adjacencyList;

    public Vertex getVertex(String label) {
        for(Vertex vertex : adjacencyList.keySet()) {
            if (vertex.getLabel().equals(label)) {
                return vertex;
            }
        }
        return null;
    }

    public int getNumVertices() {
        return adjacencyList.size();
    }
}
