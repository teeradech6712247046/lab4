package com.example.teeradechlab4;

import java.util.List;

public class CheckLisNote extends Note {
    //Attribute
    private List<String> items;

    //getter method
    private List<String> getItems() {
        return items;
    }

    //setter method
    private void setUserid(List<String> newItems) {
        this.items = newItems;
    }

    public String getSummary(){
        //String strItem = //loop for get data from List
        //return title+":"+textContent+"("+createdDate+")";
        return title+":"+"("+createdDate+")";
    }

}


