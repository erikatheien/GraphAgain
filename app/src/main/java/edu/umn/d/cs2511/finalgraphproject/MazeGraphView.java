package edu.umn.d.cs2511.finalgraphproject;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.graphics.Paint;

import java.util.LinkedList;
import androidx.annotation.Nullable;
public class MazeGraphView extends View {

    //constructor
    public MazeGraphView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initializePaint();
    }

    private int gridSize = 150;

    //DRAW HERE !!!
    Graph graph = new Graph();
    private LinkedList<Vertex> traversalResult;
    private Paint vertexPaint;
    private Paint edgePaint;
    private Paint traversalPaint;

    public void initializePaint() {
        vertexPaint = new Paint();
        vertexPaint.setColor(getResources().getColor(R.color.coral));
        vertexPaint.setStyle(Paint.Style.FILL);

        edgePaint = new Paint();
        edgePaint.setColor(getResources().getColor(R.color.palepink));
        edgePaint.setStyle(Paint.Style.STROKE);
        edgePaint.setStrokeWidth(20);

        traversalPaint = new Paint();
        traversalPaint.setColor(getResources().getColor(R.color.black));
        traversalPaint.setStyle(Paint.Style.STROKE);
        traversalPaint.setStrokeWidth(10);

    }

    /**
     * Set the graph to be displayed
     *
     * @param graph is the displayed
     */
    public void setGraph(Graph graph) {
        this.graph = graph;
        invalidate();
    }


    private LinkedList<Vertex> traversalOrder;

    public void setTraversalOrder(LinkedList<Vertex> traversalOrder) {
        this.traversalOrder = traversalOrder;
        invalidate(); // Trigger redraw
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
        Log.d("MazeGraphView", "onDraw called");
        super.onDraw(canvas);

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

        // Draw traversal order
        if (traversalOrder != null && traversalOrder.size() > 0) {
            for (int i = 0; i < traversalOrder.size(); i++) {
                drawTraversalOrder(canvas, traversalOrder.get(i), i + 1);
            }
        }
    }

    private void drawTraversalOrder(Canvas canvas, Vertex vertex, int order) {
        // Draw the order of visited vertices
        float x = Integer.parseInt(vertex.getLabel().split("_")[1]) * gridSize;
        float y = Integer.parseInt(vertex.getLabel().split("_")[2]) * gridSize;
        canvas.drawText(String.valueOf(order), x, y, traversalPaint);
    }

    /**
     * drawVertex
     *
     * draws the Vertexes using vertexPaint and coordinates
     *
     * @param canvas
     * @param vertex
     */
    private void drawVertex(Canvas canvas, Vertex vertex) {
        Log.d("MazeGraphView", "drawVertex called");
        // Implement the logic to draw a vertex on the canvas
        float x = Integer.parseInt(vertex.getLabel().split("_")[1]) * gridSize;
        float y = Integer.parseInt(vertex.getLabel().split("_")[2]) * gridSize;
        canvas.drawCircle(x , y, 20, vertexPaint);
    }

    /**
     * drawEdge
     *
     * draws the Edges using edgePaint and coordinates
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
     * drawTraversalPath
     *
     * draws the path of the traversal being used on the graph using traversalPaint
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
        canvas.drawLine(startX, startY, endX, endY, traversalPaint);
    }
}

