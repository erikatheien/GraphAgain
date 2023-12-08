package edu.umn.d.cs2511.finalgraphproject;

public interface MVP_GraphContract{

    interface View {
        //one action back from the Presenter to the view
        //update the status field to let user know DB entry was added
    }

    interface Presenter {
        //one action - add person to database

        //second action - check to see if person is in DB
    }



}