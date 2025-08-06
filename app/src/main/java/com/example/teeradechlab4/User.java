package com.example.teeradechlab4;

public abstract class User {
    //Attribute
    String username;
    int password ;

    //getter method
    public String getName(){
        return  username;
    }

    public int getpassword(){
        return password;
    }

    //setter method
    public void setName(String newuserName){
        this.username = newuserName;
    }

    public void setId(int newpassword){
        this.password = newpassword;
    }

    //Method
    abstract public String  getSummary();

    //System.out.println(username+":"+password":");


}
