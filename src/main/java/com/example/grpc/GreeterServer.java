package com.example.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public final class GreeterServer {

  private static final int PORT = 50051;

  private Server server;

  void start() throws IOException {
    server = ServerBuilder.forPort(PORT)
        .addService(new GreeterServiceImpl())
        .build()
        .start();
    System.out.println("Greeter server started on port " + PORT);

    Runtime.getRuntime().addShutdownHook(new Thread(() -> {
      System.err.println("Shutting down gRPC server");
      try {
        GreeterServer.this.stop();
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }));
  }

  void stop() throws InterruptedException {
    if (server != null) {
      server.shutdown().awaitTermination(5, TimeUnit.SECONDS);
    }
  }

  void blockUntilShutdown() throws InterruptedException {
    if (server != null) {
      server.awaitTermination();
    }
  }

  public static void main(String[] args) throws IOException, InterruptedException {
    GreeterServer greeterServer = new GreeterServer();
    greeterServer.start();
    greeterServer.blockUntilShutdown();
  }
}
