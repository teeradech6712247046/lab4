package com.example.teeradechlab4;

import java.util.List;

public class CheckLisUser extends User {
    //Attribute
    private List<String> userid;
    //getter method
    private List<String>getUserid(){
        return userid;
    }
    //setter method
    private void setUserid(List<String>newUserid) {
        this.userid = newUserid;
    }
    public String getSummary(){
        return username+":("+password+")";
    }
}
