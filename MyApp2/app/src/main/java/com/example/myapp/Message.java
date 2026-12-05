package com.example.myapp;

public class Message {
    public int id;
    public String sender, body;
    public boolean starred;

    public Message(int id, String sender, String body, boolean starred) {
        this.id = id;
        this.sender = sender;
        this.body = body;
        this.starred = starred;
    }
}
