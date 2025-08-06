package com.example.teeradechlab4;

public class textNote extends Note{
    //Attribute
    public String textContent;

    //getter method
    public String getTextContent(){
        return  textContent;
    }
    //setter method
    public void setTextContent(String newContent){
        this.textContent = newContent;
    }
    //Method
    public String getSummary(){
        return title+":"+textContent+"("+createdDate+")";
        //System.out.println(title+":"+createdDate+")");
    }
}
