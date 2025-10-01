import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;

public class HelloServer {
  public static void main(String[] args) throws Exception {
    Server server = ServerBuilder.forPort(50051)
      .addService(new GreeterImpl())
      .build()
      .start();
    System.out.println("Server started on 50051");
    server.awaitTermination();
  }

  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
    @Override
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> resp) {
      HelloReply reply = HelloReply.newBuilder()
        .setMessage("Hello " + req.getName())
        .build();
      resp.onNext(reply);
      resp.onCompleted();
    }
  }
}
