import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class HelloClient {
  public static void main(String[] args) {
    ManagedChannel ch = ManagedChannelBuilder.forAddress("localhost", 50051)
      .usePlaintext()
      .build();
    GreeterGrpc.GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(ch);
    HelloReply reply = stub.sayHello(HelloRequest.newBuilder().setName("World").build());
    System.out.println(reply.getMessage());
    ch.shutdown();
  }
}
