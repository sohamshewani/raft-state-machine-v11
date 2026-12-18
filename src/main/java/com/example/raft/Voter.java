package com.example.raft;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Voter extends RaftNodeBehavior {
    private static final Logger LOGGER = LoggerFactory.getLogger(Voter.class);

    public Voter(RaftNode raftNode) {
        super(raftNode);
    }

    @Override
    public void onHeartbeatRequest() {
        // Handle heartbeat request
    }

    @Override
    public void onVoteRequest() {
        // Handle vote request
    }

    @Override
    public void onVoteResponse() {
        // Handle vote response
    }
}