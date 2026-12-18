package com.example.raft;

public class RaftServerBootstrap {
    public static void main(String[] args) {
        RaftConfig config = new RaftConfig(50051, new String[]{"127.0.0.1"}, 100, 200, "StateMachineType", 300);
        RaftServer raftServer = new RaftServer(config.getNodePort(), new NetworkServer(new ServerBuilder<>()));
        RaftNode raftNode = new RaftNode(config, raftServer, new Follower(raftNode), new Leader(raftNode), new Voter(raftNode), new StateMachine(), new LogCompactor());
        raftNode.start();
    }
}