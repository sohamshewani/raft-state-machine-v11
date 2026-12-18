all: build run

build:
	mvn clean package

run:
	java -cp target/raft-state-machine-1.0.0.jar com.example.raft.RaftServerBootstrap
