package co.com.bancolombia.factory.entrypoints;

import static co.com.bancolombia.utils.Utils.putIfAbsent;

import co.com.bancolombia.exceptions.CleanException;
import co.com.bancolombia.factory.ModuleBuilder;
import co.com.bancolombia.factory.ModuleFactory;
import co.com.bancolombia.factory.validations.ReactiveTypeValidation;
import java.io.IOException;
import tools.jackson.databind.node.ObjectNode;

/** Factory for the A2A Spring AI Agent entry-point. */
public class EntryPointAgent implements ModuleFactory {
  private static final String ROLE_HYBRID = "hybrid";

  @Override
  public void buildModule(ModuleBuilder builder) throws IOException, CleanException {
    builder.runValidations(ReactiveTypeValidation.class);

    String agentRole = builder.getStringParam("agent-role");
    if (agentRole == null || agentRole.isBlank()) {
      agentRole = "collaborative";
    }

    boolean isCollaborative =
        agentRole.equalsIgnoreCase("collaborative") || agentRole.equalsIgnoreCase(ROLE_HYBRID);
    boolean isSupervisor =
        agentRole.equalsIgnoreCase("supervisor") || agentRole.equalsIgnoreCase(ROLE_HYBRID);
    boolean isHybrid = agentRole.equalsIgnoreCase(ROLE_HYBRID);
    boolean enableSecurity = builder.getBooleanParam("agent-enable-security");

    builder.addParam("agent-role", agentRole);
    builder.addParam("agent-is-collaborative", isCollaborative);
    builder.addParam("agent-is-supervisor", isSupervisor);
    builder.addParam("agent-is-hybrid", isHybrid);
    builder.addParam("agent-enable-security", enableSecurity);

    boolean enableKafka = builder.getBooleanParam("agent-enable-kafka");

    // Generate base templates (always)
    builder.setupFromTemplate("entry-point/agent");

    if (isSupervisor) {
      builder.setupFromTemplate("entry-point/agent/spring-ai");
    }

    // Generate Kafka modules (always, since AgentChatUseCase depends on AgentResponseGateway)
    builder.setupFromTemplate("entry-point/agent/kafka");

    // Generate MCP Client module (conditional)
    if (isCollaborative) {
      builder.setupFromTemplate("entry-point/agent/mcp-client");
      builder.setupFromTemplate("entry-point/agent/config");
    }

    // Add application.yaml properties
    String agentName = builder.getStringParam("task-param-name");
    if (agentName == null || agentName.isBlank()) {
      agentName = builder.getProjectName();
    }

    builder.appendToProperties("spring.application").put("name", agentName);
    builder.appendToProperties("spring.ai.openai").put("api-key", "${LLM_API_KEY:lm-studio}");
    builder
        .appendToProperties("spring.ai.openai")
        .put("base-url", "${LLM_URL:http://localhost:1234}");
    builder
        .appendToProperties("spring.ai.openai.chat.options")
        .put("model", "${LLM_MODEL:local-model}")
        .put("temperature", "0.0");

    builder
        .appendToProperties("agent")
        .put("id", agentName + "-id")
        .put("name", agentName)
        .put("description", "A2A Agent " + agentName)
        .put(
            "system-prompt",
            "You are a specialised agent called '"
                + agentName
                + "'. Use available MCP tools. Respond in JSON.");

    builder
        .appendToProperties("cors")
        .put("allowed-origins", "${CORS_ALLOWED_ORIGINS:http://localhost:4200}");

    if (isCollaborative) {
      builder
          .appendToProperties("spring.ai.mcp.client.streamable-http.connections.mcp-server-1")
          .put("url", "${MCP_SERVER_URL:http://localhost:8080}")
          .put("endpoint", "${MCP_SERVER_ENDPOINT:/mcp/mcp-server}");
    }

    if (enableSecurity) {
      addSecurity(builder, isCollaborative);
    }

    if (enableKafka) {
      builder
          .appendToProperties("adapters.kafka.consumer")
          .put("topic", "${KAFKA_CONSUMER_TOPIC:" + agentName + "-commands}");
      builder
          .appendToProperties("adapters.kafka.producer")
          .put("topic", "${KAFKA_PRODUCER_TOPIC:" + agentName + "-responses}");
      builder
          .appendToProperties("reactive.commons.kafka.app.connection-properties.security")
          .put("protocol", "${KAFKA_SECURITY_PROTOCOL:PLAINTEXT}");
      builder
          .appendToProperties("reactive.commons.kafka.app.connection-properties.consumer")
          .put("group-id", "${KAFKA_CONSUMER_GROUP_ID:" + agentName + "-group}");
    }
  }

  // Inbound JWT validation and, for collaborative agents, OAuth2 client credentials for the MCP
  // server. Values already defined (another provider, or the MCP entry point) are kept.
  private static void addSecurity(ModuleBuilder builder, boolean isCollaborative)
      throws IOException, CleanException {
    builder.setupFromTemplate("entry-point/agent/security");

    ObjectNode resourceServerJwt =
        builder.appendToProperties("spring.security.oauth2.resourceserver.jwt");
    putIfAbsent(
        resourceServerJwt, "issuer-uri", "https://login.microsoftonline.com/${TENANT_ID}/v2.0");
    putIfAbsent(resourceServerJwt, "client-id", "${CLIENT_ID}");
    ObjectNode jwt = builder.appendToProperties("jwt");
    putIfAbsent(
        jwt,
        "issuers",
        "https://login.microsoftonline.com/${TENANT_ID}/v2.0,https://sts.windows.net/${TENANT_ID}/");
    jwt.put("json-exp-roles", "/roles");

    if (isCollaborative) {
      builder.setupFromTemplate("entry-point/agent/mcp-client-security");
      builder
          .appendToProperties("spring.security.oauth2.client.registration.mcp-client")
          .put("provider", "entra")
          .put("client-id", "${MCP_CLIENT_ID:${CLIENT_ID}}")
          .put("client-secret", "${MCP_CLIENT_SECRET}")
          .put("authorization-grant-type", "client_credentials")
          .put("scope", "${MCP_CLIENT_SCOPE:api://${MCP_SERVER_CLIENT_ID}/.default}");
      builder
          .appendToProperties("spring.security.oauth2.client.provider.entra")
          .put("token-uri", "https://login.microsoftonline.com/${TENANT_ID}/oauth2/v2.0/token");
    }
  }
}
