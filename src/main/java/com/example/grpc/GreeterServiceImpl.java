package com.example.grpc;

import io.grpc.stub.StreamObserver;

public class GreeterServiceImpl extends GreeterGrpc.GreeterImplBase {

  @Override
  public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
    String message = greet(request.getName());
    responseObserver.onNext(HelloReply.newBuilder().setMessage(message).build());
    responseObserver.onCompleted();
  }

  static String greet(String name) {
    return "Hello, " + name + "!";
  }
}
