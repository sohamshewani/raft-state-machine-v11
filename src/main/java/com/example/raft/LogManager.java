package com.example.raft;

import java.util.List;

public class LogManager {
    private List<LogEntry> log;

    public LogManager() {
        this.log = new ArrayList<>();
    }

    public void addLogEntry(LogEntry logEntry) {
        log.add(logEntry);
    }

    public List<LogEntry> getLog() {
        return log;
    }
}