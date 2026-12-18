package com.example.raft;

import io.grpc.ServerBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RaftServer {
    private static final Logger LOGGER = LoggerFactory.getLogger(RaftServer.class);

    private final int nodePort;
    private final NetworkServer networkServer;

    public RaftServer(int nodePort, NetworkServer networkServer) {
        this.nodePort = nodePort;
        this.networkServer = networkServer;
    }

    public void start() throws Exception {
        try {
            ServerBuilder<?> serverBuilder = ServerBuilder.forPort(nodePort);
            networkServer.registerServer(serverBuilder);
            serverBuilder.build().start();
            LOGGER.info("Raft server started on port {}", nodePort);
        } catch (Exception e) {
            LOGGER.error("Failed to start Raft server", e);
            throw e;
        }
    }
}