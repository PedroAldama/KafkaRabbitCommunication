package com.flux.microservicea.entity;


public class UserEvent {

    private String id;
    private String userName;
    private String action;

    public UserEvent(String id, String userName, String action) {
        this.id = id;
        this.userName = userName;
        this.action = action;
    }
    public UserEvent(){}

    public String getId() {
        return this.id;
    }

    public String getUserName() {
        return this.userName;
    }
    public String getAction(){
        return this.action;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setAction(String action) {
        this.action = action;
    }

    @Override
    public String toString() {
        return this.id + " " + this.userName + " " + this.action;
    }
}
