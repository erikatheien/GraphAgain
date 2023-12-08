package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;

public class Vertex {

    private String vLabel;

    private LinkedList<Edge> m_adjacencyList = new LinkedList<>();
    private boolean visited;


    public Vertex() {
        vLabel = "Unassigned";
        m_adjacencyList = new LinkedList<>();
        visited = false;
    }

    public Vertex(String label) {
        vLabel = label;
        m_adjacencyList = new LinkedList<>();
        visited = false;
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
}