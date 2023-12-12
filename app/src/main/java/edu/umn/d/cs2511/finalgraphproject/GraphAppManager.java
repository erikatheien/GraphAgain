package edu.umn.d.cs2511.finalgraphproject;

public class GraphAppManager {
    private Graph graph;
    private Maze maze;

    public GraphAppManager(Maze m0) {
        maze = m0;
        graph = makeGraphFromMazeDescription(maze);
    }

    /**
     * Returns the created graph
     * @return graph
     */
    public Graph getGraph() {
        return graph;
    }

    private Graph makeGraphFromMazeDescription(Maze m) {
        //make the graph from the desc of the maze
        int[][] mazeGrid = maze.getMazeGrid();
        int rows = mazeGrid.length;
        int columns = mazeGrid[0].length;

        Graph graph = new Graph();

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < columns; j++) {
                if(mazeGrid[i][j] == 0) {
                    Vertex vertex = new Vertex(i + "," + j);
                    graph.addVertex(vertex);
                }
            }
        }

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < columns; j++) {
                if(mazeGrid[i][j] == 0) {
                    if (i > 0 && mazeGrid[i - 1][j] == 0) {
                        graph.addEdge(new Vertex(i + "," + j), new Vertex((i - 1) + "," + j));
                    }
                    if (i < rows - 1 && mazeGrid[i + 1][j] == 0) {
                        graph.addEdge(new Vertex(i + "," + j), new Vertex((i + 1) + "," + j));
                    }
                    if (j > 0 && mazeGrid[i][j - 1] == 0) {
                        graph.addEdge(new Vertex(i + "," + j), new Vertex(i + "," + (j - 1)));
                    }
                    if (j < columns - 1 && mazeGrid[i][j + 1] == 0) {
                        graph.addEdge(new Vertex(i + "," + j), new Vertex(i + "," + (j + 1)));
                    }
                }
            }
        }

        return graph;
    }

    /**
     * Initializes the graph in presenter
     * @return graph
     */
    public Graph initializeGraph() {
        graph = makeGraphFromMazeDescription(maze);
        return graph;
    }
}
