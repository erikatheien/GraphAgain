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
        Map<Vertex, Float> distances = dijkstras.dijkstrasTraversal(graphManager.getGraph(), startNode);
        LinkedList<Vertex> shortestPath = reconstructShortestPath(distances, startNode, endNode);

        view.displayShortestPath(shortestPath);
    }
    private LinkedList<Vertex> reconstructShortestPath(Map<Vertex, Float> distances, Vertex startNode, Vertex endNode) {
        LinkedList<Vertex> path = new LinkedList<>();
        Vertex current = endNode;

        while (current != null) {
            path.addFirst(current);
            current = getPreviousVertex(distances, current);
        }

        return path;
    }

    private Vertex getPreviousVertex(Map<Vertex, Float> distances, Vertex currentVertex) {
        float currentDistance = distances.get(currentVertex);

        for (Edge edge : currentVertex.getAdjacencyList()) {
            Vertex neighbor = edge.getNeighborVertex(currentVertex);
            float edgeWeight = edge.getWeight();
            float newDistance = distances.get(currentVertex) - edgeWeight;

            if (newDistance == distances.get(neighbor)) {
                return neighbor;
            }
        }

        return null;
    }
}

