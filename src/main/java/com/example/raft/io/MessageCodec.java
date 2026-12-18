package com.example.raft.io;

public class MessageCodec {
    public GenericMessage encode(Object message) {
        // Encode message
        return new GenericMessage("", "");
    }

    public Object decode(GenericMessage message) {
        // Decode message
        return null;
    }
}