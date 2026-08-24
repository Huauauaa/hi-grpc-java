# hi-grpc-java

Minimal gRPC Java demo: unary `SayHello` RPC.

## Prerequisites

- JDK 17+
- Maven 3.8+

## Build

```bash
mvn clean package
```

## Run

Terminal 1 — start server:

```bash
mvn exec:java -Dexec.mainClass=com.example.grpc.GreeterServer
```

Terminal 2 — call client:

```bash
mvn exec:java -Dexec.mainClass=com.example.grpc.GreeterClient -Dexec.args="Alice"
```

Expected output:

```
Hello, Alice!
```

## Test

```bash
mvn test
```

## Layout

| Path | Purpose |
|------|---------|
| `src/main/proto/greeter.proto` | Service definition |
| `GreeterServer.java` | gRPC server (port 50051) |
| `GreeterClient.java` | Blocking client |
| `GreeterServiceImpl.java` | Service implementation |
