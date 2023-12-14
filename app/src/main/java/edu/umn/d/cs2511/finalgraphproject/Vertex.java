package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;
import java.util.Objects;

public class Vertex {

    private String vLabel;
    private LinkedList<Edge> m_adjacencyList;
    private boolean visited;

    public Vertex(String label) {
        this.vLabel = label;
        this.m_adjacencyList = new LinkedList<>();
        this.visited = false;
    }

    public String getLabel() {
        return vLabel;
    }

    public void setLabel(String vLabel) {
        this.vLabel = vLabel;
    }

    //Vertices should be marked as having been visited:
    public boolean getVisitStatus() {
        return visited;
    }

    public void setVisitStatus(boolean visited) {
        this.visited = visited;
    }

    public void addEdge(Edge edge) {
        m_adjacencyList.add(edge);
    }

    public void removeEdge(Edge edge) {
        m_adjacencyList.remove(edge);
    }


    public LinkedList<Edge> getAdjacencyList() {
        return m_adjacencyList;
    }

    @Override
    public String toString() {
        return "Vertex{" +
                "vLabel='" + vLabel + '\'' +
                ", visited=" + visited +
                // You can add more information if needed
                '}';
    }

//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) {
//            return true;
//        }
//        if (obj == null || getClass() != obj.getClass()) {
//            return false;
//        }
//        Vertex otherVertex = (Vertex) obj;
//        return Objects.equals(vLabel, otherVertex.vLabel);
//    }
//
//    // Also override hashCode for consistency
//    @Override
//    public int hashCode() {
//        return Objects.hash(vLabel);
//    }
}