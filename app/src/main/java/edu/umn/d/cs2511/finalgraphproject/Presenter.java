package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;
import java.util.Map;

public class Presenter implements MVP_GraphContract.Presenter {
    //needs to have access to mazeView
    private MVP_GraphContract.View view;
    private Graph newGraph = new Graph();
    private GraphTraversal breadthFirst;
    private GraphTraversal dijkstras;
    private GraphAppManager graphManager;

    public Presenter() {
        //graph manager initialization
        graphManager = new GraphAppManager();

        breadthFirst = new GraphTraversal(newGraph);

        dijkstras = new GraphTraversal(newGraph);

    }

    @Override
    public void attachView(MVP_GraphContract.View view) {
        this.view = view;
    }

    @Override
    public void detachView() {
        this.view = null;
    }

    @Override
    public void initializeGraph() {
        graphManager.initializeGraph();
        Graph graph = graphManager.getGraph();
        view.displayGraph(graph);
    }

    public void traverseWithBreadthFirst(Vertex source) {
        LinkedList<Vertex> traversalOrder = graphManager.getBreadthFirstTraversalOrder(source);
        breadthFirst.breadthFirstTraversal(source);
    }

    public LinkedList<Vertex> getTraversalOrder() {
        return breadthFirst.vertexOrdering();
    }

    //fix
    public void traverseWithDijkstras(Vertex source) {
        dijkstras.dijkstrasTraversal(newGraph, source);
    }
}

