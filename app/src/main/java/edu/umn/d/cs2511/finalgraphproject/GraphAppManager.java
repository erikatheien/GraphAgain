package edu.umn.d.cs2511.finalgraphproject;

import java.util.LinkedList;

public class GraphAppManager {
    private Graph graph;
    private Vertex sourceVertex;
    private MazeGraphView mazeGraphView;

    public GraphAppManager() {
        graph = makeGraphFromMazeDescription();
    }

    /**
     * Returns the created graph
     * @return graph
     */
    public Graph getGraph() {
        return graph;
    }

    /**
     * Keeps track of the breadth first traversal order so it can be drawn
     *
     * @param source beginning vertex
     * @return the traversal order
     */
    public LinkedList<Vertex> getBreadthFirstTraversalOrder(Vertex source) {
        GraphTraversal graphTraversal = new GraphTraversal(graph);
        graphTraversal.breadthFirstTraversal(source);

        sourceVertex = source;

        if (mazeGraphView != null) {
            mazeGraphView.setTraversalOrder(graphTraversal.vertexOrdering());
        }

        return graphTraversal.vertexOrdering();
    }

    public void setMazeGraphView(MazeGraphView mazeGraphView) {
        this.mazeGraphView = mazeGraphView;
    }

    /**
     * Creates a graph from maze :3
     * 0 = open paths and 1s = closed paths, very very simple maze/graph
     *
     * @return A graph object for the maze
     */
    public Graph makeGraphFromMazeDescription() {
        int[][] mazeGrid = {
                {1, 1, 1, 1, 1},
                {0, 0, 0, 0, 1},
                {1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0},
                {1, 1, 1, 1, 1}
        };

        Graph graph = new Graph();

        //starting node set!
        int sourceVertexRow = 1;
        int sourceVertexColumn = 2;

        sourceVertex = null;

        for (int i = 0; i < mazeGrid.length; i++) {
            for (int j = 0; j < mazeGrid[0].length; j++) {
                if (mazeGrid[i][j] == 0) {
                    String label = "Vertex_" + i + "_" + j;
                    Vertex vertex = new Vertex(label);
                    graph.addVertex(vertex);

                    //checking if current node matches the set coords
                    if (i == sourceVertexRow && j == sourceVertexColumn) {
                        sourceVertex = vertex;
                    }
                }
            }
        }

        for (int i = 0; i < mazeGrid.length; i++) {
            for (int j = 0; j < mazeGrid[0].length; j++) {
                if (mazeGrid[i][j] == 0) {
                    Vertex currentVertex = graph.getVertex("Vertex_" + i + "_" + j);

                    //connect to left
                    if (j > 0 && mazeGrid[i][j - 1] == 0) {
                        Vertex leftNeighbor = graph.getVertex("Vertex_" + i + "_" + (j - 1));
                        graph.addEdge(currentVertex, leftNeighbor, 1.0f);
                    }

                    //right neighbor
                    if (j < mazeGrid[0].length - 1 && mazeGrid[i][j + 1] == 0) {
                        Vertex rightNeighbor = graph.getVertex("Vertex_" + i + "_" + (j + 1));
                        graph.addEdge(currentVertex, rightNeighbor, 1.0f);
                    }

                    //upper neighbor
                    if (i > 0 && mazeGrid[i - 1][j] == 0) {
                        Vertex upperNeighbor = graph.getVertex("Vertex_" + (i - 1) + "_" + j);
                        graph.addEdge(currentVertex, upperNeighbor, 1.0f);
                    }

                    //lower
                    if (i < mazeGrid.length - 1 && mazeGrid[i + 1][j] == 0) {
                        Vertex lowerNeighbor = graph.getVertex("Vertex_" + (i + 1) + "_" + j);
                        graph.addEdge(currentVertex, lowerNeighbor, 1.0f);
                    }
                }
            }
        }

        //traversal...occurs:
        GraphTraversal graphTraversal = new GraphTraversal(graph);
        graphTraversal.breadthFirstTraversal(sourceVertex);

        if (mazeGraphView != null) {
            mazeGraphView.setTraversalOrder(graphTraversal.vertexOrdering());
        }

        return graph;
    }

    /**
     *
     * @return the sourceVertex used to traverse
     */
    public Vertex getSourceVertex() {
        return sourceVertex;
    }

    /**
     * Initializes the graph in presenter
     *
     * @return graph representation
     */
    public Graph initializeGraph() {
        graph = makeGraphFromMazeDescription();
        return graph;
    }
}
