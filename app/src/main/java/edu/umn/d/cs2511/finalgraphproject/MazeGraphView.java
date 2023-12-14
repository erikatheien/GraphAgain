package edu.umn.d.cs2511.finalgraphproject;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.graphics.Paint;

import java.util.LinkedList;
import androidx.annotation.Nullable;
public class MazeGraphView extends View {

    public MazeGraphView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initializePaint();
    }

    private int gridSize = 100;

    //DRAW HERE !!!
    private Graph graph;
    private LinkedList<Vertex> traversalResult;
    private Paint vertexPaint;
    private Paint edgePaint;

    /**
     *
     */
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

    /**
     *
     * @param graph
     */
    public void setGraph(Graph graph) {
        graph = new Graph();
        this.graph = graph;
        invalidate();
    }

    /**
     *
     * @param traversalResult
     */
    public void setTraversalResult(LinkedList<Vertex> traversalResult) {
        this.traversalResult = traversalResult;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (graph != null) {
            // Draw vertices
            for (Vertex vertex : graph.getVertices()) {
                drawVertex(canvas, vertex);
            }

            // Draw edges
            for (Vertex vertex : graph.getVertices()) {
                for (Edge edge : vertex.getAdjacencyList()) {
                    drawEdge(canvas, edge);
                }
            }

            // Draw traversal path
            if (traversalResult != null && traversalResult.size() > 1) {
                for (int i = 0; i < traversalResult.size() - 1; i++) {
                    Vertex currentVertex = traversalResult.get(i);
                    Vertex nextVertex = traversalResult.get(i + 1);
                    drawTraversalPath(canvas, currentVertex, nextVertex);
                }
            }
        }
    }

    /**
     *
     * @param canvas
     * @param vertex
     */
    private void drawVertex(Canvas canvas, Vertex vertex) {
        // Implement the logic to draw a vertex on the canvas
        float x = Integer.parseInt(vertex.getLabel().split("_")[1]) * gridSize;
        float y = Integer.parseInt(vertex.getLabel().split("_")[2]) * gridSize;
        canvas.drawCircle(x , y, 20, vertexPaint);
    }

    /**
     *
     * @param canvas
     * @param edge
     */
    private void drawEdge(Canvas canvas, Edge edge) {
        int startX = Integer.parseInt(edge.getSource().getLabel().split("_")[1]) * gridSize;
        int startY = Integer.parseInt(edge.getSource().getLabel().split("_")[2]) * gridSize;
        int endX = Integer.parseInt(edge.getDestination().getLabel().split("_")[1]) * gridSize;
        int endY = Integer.parseInt(edge.getDestination().getLabel().split("_")[2]) * gridSize;

        canvas.drawLine(startX, startY, endX, endY, edgePaint);
    }

    /**
     *
     * @param canvas
     * @param currentVertex
     * @param nextVertex
     */
    private void drawTraversalPath(Canvas canvas, Vertex currentVertex, Vertex nextVertex) {
        int startX = Integer.parseInt(currentVertex.getLabel().split("_")[1]) * gridSize;
        int startY = Integer.parseInt(currentVertex.getLabel().split("_")[2]) * gridSize;
        int endX = Integer.parseInt(nextVertex.getLabel().split("_")[1]) * gridSize;
        int endY = Integer.parseInt(nextVertex.getLabel().split("_")[2]) * gridSize;
        canvas.drawLine(startX, startY, endX, endY, edgePaint);
    }
}

