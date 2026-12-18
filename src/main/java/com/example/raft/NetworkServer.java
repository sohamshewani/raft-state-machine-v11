package com.example.raft;

import io.grpc.ServerBuilder;

public class NetworkServer {
    private final ServerBuilder<?> serverBuilder;

    public NetworkServer(ServerBuilder<?> serverBuilder) {
        this.serverBuilder = serverBuilder;
    }

    public void registerServer(ServerBuilder<?> serverBuilder) {
        // Register the server
    }
}