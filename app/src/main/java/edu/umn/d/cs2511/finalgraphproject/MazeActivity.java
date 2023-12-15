package edu.umn.d.cs2511.finalgraphproject;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import java.util.LinkedList;

public class MazeActivity extends AppCompatActivity implements MVP_GraphContract.View {

    MazeGraphView mazeGraphView;
    GraphAppManager graphAppManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maze);

        mazeGraphView = findViewById(R.id.mazeGraphView);
        graphAppManager = new GraphAppManager();

        //get graph from graphappmanager
        Graph graphObject = graphAppManager.getGraph();

        //display graph and traversal upon creation
        displayGraph(graphObject);
        traverseAndDisplay();
        graphAppManager.setMazeGraphView(mazeGraphView);
    }

    private void traverseAndDisplay() {
        // Traverse the graph and get the result
        LinkedList<Vertex> traverseResult = graphAppManager.getBreadthFirstTraversalOrder(graphAppManager.getSourceVertex());

        // Display the traversal result
        displayTraverseResult(traverseResult);
    }

    @Override
    public void displayGraph(Graph graphObject) {
        mazeGraphView.setGraph(graphObject);

    }
//    @Override
//    public void displayShortestPath(LinkedList<Vertex> shortestPath) {
//
//    }
//
    @Override
    public void displayTraverseResult(LinkedList<Vertex> traverseResult) {
        mazeGraphView.setTraversalResult(traverseResult);
    }
}