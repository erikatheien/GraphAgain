package edu.umn.d.cs2511.finalgraphproject;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

import java.util.LinkedList;

public class MazeGraphView extends View {

    private Graph graph;
    private LinkedList<Vertex> traversalResult;

    public MazeGraphView(Context context) {
        super(context);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Draw vertices
        for (Vertex vertex : graph.getVertices()) {
            // Draw each vertex at its position
        }

        // Draw edges
        for (Vertex vertex : graph.getVertices()) {
            Edge[] edges = graph.getEdges(vertex);
            for (Edge edge : edges) {
                //Draw edge between edge.getSource() and edge.getDestination()
            }
        }

        // Draw traversal path
        if (traversalResult != null && traversalResult.size() > 1) {
            for (int i = 0; i < traversalResult.size() - 1; i++) {
                Vertex currentVertex = traversalResult.get(i);
                Vertex nextVertex = traversalResult.get(i + 1);
            }
        }
    }
}

