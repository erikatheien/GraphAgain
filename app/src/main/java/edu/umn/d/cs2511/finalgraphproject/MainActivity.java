package edu.umn.d.cs2511.finalgraphproject;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageButton;

import android.util.Log;

import java.util.LinkedList;


public class MainActivity extends AppCompatActivity implements MVP_GraphContract.View {

    //variables
    private ImageButton sealButton;
    private boolean isImage1 = true;

    private MVP_GraphContract.Presenter presenter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sealButton = findViewById(R.id.sealButtonID);

        sealButton.setOnClickListener(v -> {
            Log.d("Seal button", "Button clicked");
            // Your existing logic to toggle between two images
            if (isImage1) {
                Log.d("SealButton", "Changing to seal2");
                sealButton.setImageResource(R.drawable.seal_2);
            } else {
                Log.d("SealButton", "Changing to seal1 I HOPE");
                sealButton.setImageResource(R.drawable.seal_1);
            }
            sealButton.invalidate();
            isImage1 = !isImage1;
        });
        //presenter = new Presenter(this);
    }

    @SuppressLint("SetTextI18n")
    public void beginOnClick(View view) {
        Intent intent = new Intent(MainActivity.this, MazeActivity.class);
        startActivity(intent);
    }

    //these need to not ...be here:

    @Override
    public void displayGraph(Graph graph) {

    }

    @Override
    public void displayShortestPath(LinkedList<Vertex> shortestPath) {

    }

    @Override
    public void displayTraverseResult(LinkedList<Vertex> traverseResult) {

    }
}