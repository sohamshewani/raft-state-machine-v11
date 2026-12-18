package com.example.raft;

public class RaftConfig {
    private int nodePort;
    private String[] memberList;
    private int heartbeatInterval;
    private int electionTimeout;
    private String stateMachineType;
    private int logCompactionInterval;

    public RaftConfig(int nodePort, String[] memberList, int heartbeatInterval, int electionTimeout, String stateMachineType, int logCompactionInterval) {
        this.nodePort = nodePort;
        this.memberList = memberList;
        this.heartbeatInterval = heartbeatInterval;
        this.electionTimeout = electionTimeout;
        this.stateMachineType = stateMachineType;
        this.logCompactionInterval = logCompactionInterval;
    }

    public int getNodePort() {
        return nodePort;
    }

    public String[] getMemberList() {
        return memberList;
    }

    public int getHeartbeatInterval() {
        return heartbeatInterval;
    }

    public int getElectionTimeout() {
        return electionTimeout;
    }

    public String getStateMachineType() {
        return stateMachineType;
    }

    public int getLogCompactionInterval() {
        return logCompactionInterval;
    }
}