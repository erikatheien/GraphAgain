package edu.umn.d.cs2511.finalgraphproject;

public class GraphAppManager {
    private Graph graph;
    //private Maze maze;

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

    public void makeMaze(){

        Vertex vertexA = new Vertex("A");
        Vertex vertexB = new Vertex("B");
        Vertex vertexC = new Vertex("C");
        Vertex vertexD = new Vertex("D");

        graph.addVertex(vertexA);
        graph.addVertex(vertexB);
        graph.addVertex(vertexC);
        graph.addVertex(vertexD);

        graph.addEdge(vertexA, vertexB, 1.0f);
        graph.addEdge(vertexB, vertexC, 2.0f);
        graph.addEdge(vertexC, vertexD, 1.0f);

        graph.addEdge(vertexB, vertexD, 5.0f);
        graph.addEdge(vertexA, vertexC, 4.0f);
        graph.addEdge(vertexA, vertexD, 8.0f);

        Vertex sourceVertex = new Vertex("A");

        GraphTraversal graphTraversal = new GraphTraversal(graph);
        graphTraversal.dijkstrasTraversal(graph, sourceVertex);

    }

    private Graph makeGraphFromMazeDescription() {
        int[][] mazeGrid = {
                {1, 1, 1, 1, 1},
                {0, 0, 0, 0, 1},
                {1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0},
                {1, 1, 1, 1, 1}
        };

        Graph graph = new Graph();

        for (int i = 0; i < mazeGrid.length; i++) {
            for (int j = 0; j < mazeGrid[0].length; j++) {
                if (mazeGrid[i][j] == 0) {
                    Vertex vertex = new Vertex(i + "," + j);
                    graph.addVertex(vertex);
                }
            }
        }

        for (int i = 0; i < mazeGrid.length; i++) {
            for (int j = 0; j < mazeGrid[0].length; j++) {
                if (mazeGrid[i][j] == 0) {
                    Vertex currentVertex = new Vertex(i + "," + j);

                    // Check and connect to the neighbors with weights
                    connectNeighbor(graph, mazeGrid, i, j - 1, currentVertex, 1.0f); // Left
                    connectNeighbor(graph, mazeGrid, i, j + 1, currentVertex, 1.0f); // Right
                    connectNeighbor(graph, mazeGrid, i - 1, j, currentVertex, 1.0f); // Up
                    connectNeighbor(graph, mazeGrid, i + 1, j, currentVertex, 1.0f); // Down
                }
            }
        }

        return graph;
    }

    private void connectNeighbor(Graph graph, int[][] mazeGrid, int neighborRow, int neighborCol, Vertex currentVertex, float weight) {
        int rows = mazeGrid.length;
        int columns = mazeGrid[0].length;

        if (neighborRow >= 0 && neighborRow < rows && neighborCol >= 0 && neighborCol < columns && mazeGrid[neighborRow][neighborCol] == 0) {
            Vertex neighborVertex = new Vertex(neighborRow + "," + neighborCol);
            graph.addEdge(currentVertex, neighborVertex, weight);
        }
    }
    /**
     * Initializes the graph in presenter
     * @return graph
     */
    public Graph initializeGraph() {
        graph = makeGraphFromMazeDescription();
        return graph;
    }
}
