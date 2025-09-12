package com.aipoweredbot;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AppGrpcRunner implements ApplicationRunner {

    @Value("${grpc.port}")
    private int grpcPort;

    private final UserServiceGrpcImpl userServiceGrpc;

    public AppGrpcRunner(UserServiceGrpcImpl userServiceGrpc) {
        this.userServiceGrpc = userServiceGrpc;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Server server = ServerBuilder.forPort(grpcPort)
                .addService(userServiceGrpc)
                .build()
                .start();

        System.out.println("gRPC Server started, listening on port " + grpcPort);

        // 异步等待，不阻塞 Spring Boot
        new Thread(() -> {
            try {
                server.awaitTermination();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}
