package edu.umn.d.cs2511.finalgraphproject;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.graphics.Paint;

import java.util.LinkedList;

public class MazeGraphView extends View {

    //DRAW HERE !!!
    private Graph graph;
    private LinkedList<Vertex> traversalResult;
    private Paint vertexPaint;
    private Paint edgePaint;

    public MazeGraphView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initializePaint();
    }

    public void initializePaint() {
        vertexPaint = new Paint();
        vertexPaint.setColor(getResources().getColor(R.color.coral));
        vertexPaint.setStyle(Paint.Style.FILL);

        edgePaint = new Paint();
        // set color and stroke width
        edgePaint.setColor(getResources().getColor(R.color.palepink));
        edgePaint.setStyle(Paint.Style.STROKE);
        edgePaint.setStrokeWidth(5);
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
    private void drawVertex(Canvas canvas, Vertex vertex) {
        // Implement the logic to draw a vertex on the canvas
    }

    private void drawEdge(Canvas canvas, Edge edge) {
        // Implement the logic to draw an edge on the canvas
    }

    private void drawTraversalPath(Canvas canvas, Vertex currentVertex, Vertex nextVertex) {
        // Implement the logic to draw the traversal path on the canvas
    }
}

