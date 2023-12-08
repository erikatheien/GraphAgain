package edu.umn.d.cs2511.finalgraphproject;

public class GraphAppManager {
    private Graph graph;
    private Maze maze;

    public GraphAppManager(Maze m0) {
        maze = m0;
        graph = makeGraphFromMazeDescription(maze);
    }

    public Graph getGraph() {
        return graph;
    }

    private Graph makeGraphFromMazeDescription(Maze m) {
        //make the graph from the desc of the maze
        int[][] mazeGrid = maze.getMazeGrid();
        Graph graph = new Graph();
        return graph;

    }
}
