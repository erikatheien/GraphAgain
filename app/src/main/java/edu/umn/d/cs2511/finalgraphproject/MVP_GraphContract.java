package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;

public interface MVP_GraphContract{

    interface View {
        // Display the graph in the UI
        void displayGraph(Graph graph);

        // Display the shortest path in the UI
        void displayShortestPath(LinkedList<Vertex> shortestPath);

        void displayTraverseResult(LinkedList<Vertex> traverseResult);
    }

    interface Presenter {

        void attachView(View view);

        // Detach the view from the presenter
        void detachView();

        // Initialize or load the graph data
        void initializeGraph();

        // Perform a graph traversal using breadth-first search
        void traverseWithBreadthFirst(Vertex startNode);

        // Perform a graph traversal using Dijkstra's algorithm
        void traverseWithDijkstras(Vertex startNode, Vertex endNode);
        //second action - check to see if person is in DB
    }



}