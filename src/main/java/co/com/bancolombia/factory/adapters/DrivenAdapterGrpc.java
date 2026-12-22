package co.com.bancolombia.factory.adapters;

import co.com.bancolombia.exceptions.CleanException;
import co.com.bancolombia.factory.ModuleBuilder;
import co.com.bancolombia.factory.ModuleFactory;
import java.io.IOException;

public class DrivenAdapterGrpc implements ModuleFactory {

  @Override
  public void buildModule(ModuleBuilder builder) throws IOException, CleanException {
    builder
        .appendToProperties("spring.grpc.client.channel.example-service")
        .put("target", "static://localhost:9090");
    // Default deadline so a call can't hang forever if the server never answers
    builder
        .appendToProperties("spring.grpc.client.channel.example-service.default")
        .put("deadline", "${GRPC_CLIENT_DEADLINE:5s}");
    if (builder.isReactive()) {
      builder.getLogger().lifecycle("Generating gRPC consumer for reactive project");
      builder.setupFromTemplate("driven-adapter/grpc/reactive");
    } else {
      builder.getLogger().lifecycle("Generating gRPC consumer for imperative project");
      builder.setupFromTemplate("driven-adapter/grpc");
    }
  }
}
