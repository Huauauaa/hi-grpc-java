package com.example.grpc;

import io.grpc.stub.StreamObserver;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GreeterServiceImplTest {

  @Test
  void greetBuildsMessage() {
    assertEquals("Hello, Alice!", GreeterServiceImpl.greet("Alice"));
  }

  @Test
  void sayHelloReturnsReply() throws InterruptedException {
    GreeterServiceImpl service = new GreeterServiceImpl();
    CountDownLatch done = new CountDownLatch(1);
    AtomicReference<HelloReply> replyRef = new AtomicReference<>();

    service.sayHello(
        HelloRequest.newBuilder().setName("Bob").build(),
        new StreamObserver<>() {
          @Override
          public void onNext(HelloReply value) {
            replyRef.set(value);
          }

          @Override
          public void onError(Throwable t) {
            done.countDown();
          }

          @Override
          public void onCompleted() {
            done.countDown();
          }
        });

    assertTrue(done.await(1, TimeUnit.SECONDS));
    assertEquals("Hello, Bob!", replyRef.get().getMessage());
  }
}
