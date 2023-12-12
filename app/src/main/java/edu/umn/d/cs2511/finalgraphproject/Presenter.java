package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;
import java.util.Map;

public class Presenter implements MVP_GraphContract.Presenter {
    private GraphTraversal breadthFirst;
    private GraphTraversal dijkstras;
    private GraphAppManager graphManager;

    private MVP_GraphContract.View view;

    public Presenter() {
        breadthFirst = new GraphTraversal();
        dijkstras = new GraphTraversal();
        //add maze object somehow???
        graphManager = new GraphAppManager(new Maze());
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

    public void traverseWithBreadthFirst(Vertex startNode) {
        LinkedList<Vertex> traverseResult = breadthFirst.breadthFirstTraversal(graphManager.getGraph(), startNode);
        view.displayTraverseResult(traverseResult);
    }

    public void traverseWithDijkstras(Vertex startNode, Vertex endNode) {
        LinkedList<Vertex> shortestPath = dijkstras.dijkstrasTraversal(graphManager.getGraph(), startNode, endNode);
        view.displayShortestPath(shortestPath);
    }
}

