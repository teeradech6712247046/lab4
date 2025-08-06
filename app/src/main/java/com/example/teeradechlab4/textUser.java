package com.example.teeradechlab4;

public class textUser extends User{
    //Attribute
    private String textName;

    //getter Method
    public String getTextName() {
        return username;
    }
    //setter method
    public void setTextName(String newName){
        this.textName = newName;
    }
    //Method
    public String  getSummary(){
        return username+":("+password+")";
    }

    //return System.out.println(username+","+password",");
}
