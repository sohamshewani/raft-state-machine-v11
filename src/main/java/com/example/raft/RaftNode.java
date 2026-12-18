package com.example.raft;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RaftNode {
    private static final Logger LOGGER = LoggerFactory.getLogger(RaftNode.class);

    private final RaftConfig config;
    private final RaftServer raftServer;
    private final Follower follower;
    private final Leader leader;
    private final Voter voter;
    private final StateMachine stateMachine;
    private final LogCompactor logCompactor;

    public RaftNode(RaftConfig config, RaftServer raftServer, Follower follower, Leader leader, Voter voter, StateMachine stateMachine, LogCompactor logCompactor) {
        this.config = config;
        this.raftServer = raftServer;
        this.follower = follower;
        this.leader = leader;
        this.voter = voter;
        this.stateMachine = stateMachine;
        this.logCompactor = logCompactor;
    }

    public void start() {
        try {
            raftServer.start();
            follower.start();
            leader.start();
            voter.start();
            stateMachine.start();
            logCompactor.start();
        } catch (Exception e) {
            LOGGER.error("Failed to start Raft node", e);
        }
    }
}