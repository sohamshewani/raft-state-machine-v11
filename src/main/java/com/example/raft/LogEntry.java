package com.example.raft;

public class LogEntry {
    private String data;

    public LogEntry(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }
}