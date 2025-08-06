package com.example.teeradechlab4;

public abstract class Note {
    //Attribute
    public String title;
    public String createdDate;

    //getter method
    public String getTitle(){
        return title;
    }
    public String getCreatedDate(){
        return createdDate;
    }

    //setter method
    public void setTitle(String newTitle){
        this.title = newTitle;

    }
    public void setCreatedDate(String newCreatedDate){
        this.createdDate=newCreatedDate;
    }

    //Method
    abstract public String  getSummary();

    //System.out.println(title+":"+content+"("+createdDate+")");

}