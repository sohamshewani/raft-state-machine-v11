package com.example.raft.io;

public class GenericMessage {
    private String type;
    private String data;

    public GenericMessage(String type, String data) {
        this.type = type;
        this.data = data;
    }

    public String getType() {
        return type;
    }

    public String getData() {
        return data;
    }
}