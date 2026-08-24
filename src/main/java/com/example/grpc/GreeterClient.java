package com.example.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.concurrent.TimeUnit;

public final class GreeterClient {

  private static final String TARGET = "localhost:50051";

  private final ManagedChannel channel;
  private final GreeterGrpc.GreeterBlockingStub blockingStub;

  GreeterClient(ManagedChannel channel) {
    this.channel = channel;
    blockingStub = GreeterGrpc.newBlockingStub(channel);
  }

  String greet(String name) {
    HelloReply reply = blockingStub.sayHello(HelloRequest.newBuilder().setName(name).build());
    return reply.getMessage();
  }

  void shutdown() throws InterruptedException {
    channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
  }

  public static void main(String[] args) throws InterruptedException {
    String name = args.length > 0 ? args[0] : "World";
    ManagedChannel channel = ManagedChannelBuilder.forTarget(TARGET)
        .usePlaintext()
        .build();
    GreeterClient client = new GreeterClient(channel);
    try {
      System.out.println(client.greet(name));
    } finally {
      client.shutdown();
    }
  }
}
