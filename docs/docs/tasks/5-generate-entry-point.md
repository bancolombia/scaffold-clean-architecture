---
sidebar_position: 6
---

# Generate Entry Point

The **`generateEntryPoint | gep`** task will generate a module in Infrastructure layer, this task has one required
parameter `type`. <br/>
Whether you'll use generic one also parameter `name` is required.

```shell
gradle generateEntryPoint --type=[entryPointType]
gradle gep --type [entryPointType]
```

| Type                  | Name                                   | Parameter            | Values                                | Default                |
|-----------------------|----------------------------------------|----------------------|---------------------------------------|------------------------|
| **generic**           | Empty Entry Point                      | `--name`             | String                                | -                      |
| **grpc**              | gRPC Server Entry Point                | -                    | -                                     | -                      |
| **asynceventhandler** | Async Event Handler                    | `--eda`              | `true`, `false`                       | `false`                |
|                       |                                        | `--tech`             | `rabbitmq`, `kafka`, `rabbitmq,kafka` | `rabbitmq`             |
| **graphql**           | API GraphQL                            | `--pathgql`          | String (path)                         | `/graphql`             |
| **kafka**             | Kafka Consumer                         | -                    | -                                     | -                      |
| **mcp**               | MCP Server (Model Context Protocol)    | `--name`             | String                                | -                      |
|                       |                                        | `--enable-tools`     | `true`, `false`                       | `true`                 |
|                       |                                        | `--enable-resources` | `true`, `false`                       | `true`                 |
|                       |                                        | `--enable-prompts`   | `true`, `false`                       | `true`                 |
|                       |                                        | `--enable-security`  | `true`, `false`                       | `true`                 |
|                       |                                        | `--enable-audit`     | `true`, `false`                       | `true`                 |
| **mq**                | JMS MQ Client to listen messages       | -                    | -                                     | -                      |
| **restmvc**           | API REST (Spring Boot Starter Webmvc)   | `--server`           | `tomcat`, `jetty`                     | `tomcat`               |
|                       |                                        | `--authorization`    | `true`, `false`                       | `false`                |
|                       |                                        | `--versioning`       | `HEADER`, `PATH`, `NONE`              | `NONE`                 | 
|                       |                                        | `--from-swagger`     | Contract path or URL (see below)      | `swagger.yaml`         |
|                       |                                        | `--swagger`          | `true`, `false`                       | `false`                |
| **rsocket**           | Rsocket Controller Entry Point         | -                    | -                                     | -                      |
| **sqs**               | SQS Listener                           | -                    | -                                     | -                      |
| **webflux**           | API REST (Spring Boot Starter WebFlux) | `--router`           | `true`, `false`                       | `true`                 |
|                       |                                        | `--authorization`    | `true`, `false`                       | `false`                |
|                       |                                        | `--versioning`       | `HEADER`, `PATH`, `NONE`              | `NONE`                 |
|                       |                                        | `--from-swagger`     | Contract path or URL (see below)      | `swagger.yaml`         |
|                       |                                        | `--swagger`          | `true`, `false`                       | `false`                |
| **kafkastrimzi**      | Kafka Strimzi Consumer Entry Point     | `--name`             | String                                | -                      |
|                       |                                        | `--topic-consumer`  | String (topic name)                   | `test-with-registries` |
| **agent**             | Spring AI A2A Reactive Agent           | `--name`             | String                                | project name           |
|                       |                                        | `--agent-enable-kafka` | `true`, `false`                     | `true`                 |
|                       |                                        | `--agent-enable-mcp-client` | `true`, `false`                | `true`                 |
|                       |                                        | `--agent-role`       | `collaborative`, `supervisor`, `hybrid` | `collaborative`     |
|                       |                                        | `--agent-enable-security` | `true`, `false`           | `true`                 |

`--from-swagger` receives the OpenAPI contract file (`.yaml` or `.json`) in one of these forms:

- A path relative to the project root, for example `--from-swagger=swagger.yaml` or `--from-swagger=contracts/swagger.yaml`.
- An absolute path, for example `--from-swagger=C:\contracts\swagger.yaml` or `--from-swagger=/home/user/contracts/swagger.yaml`.
- A `file:` URI, for example `--from-swagger=file:///home/user/contracts/swagger.yaml`.
- An `http(s)` URL that returns the contract file itself, for example `--from-swagger=https://example.com/api/swagger.yaml`.
  A web page such as the Swagger UI does not work; use the URL of the YAML or JSON document it loads.

```shell
gradle gep --type=webflux --from-swagger=swagger.yaml
```

Additionally, if you'll use a `restmvc`, you can specify the web server on which the application will run. By default,
Tomcat.

| Reference for **serverOption** | Name                    |
|--------------------------------|-------------------------|
| tomcat                         | Tomcat server (default) |
| jetty                          | Jetty server            |

```shell
gradle generateEntryPoint --type=restmvc --server=[serverOption]
gradle gep --type=restmvc --server=[serverOption]
```

_**This task will generate something like that:**_

   ```bash
   📦infrastructure
   ┣ 📂entry-points
   ┃ ┗ 📂generic
   ┃ ┃ ┣ 📂src
   ┃ ┃ ┃ ┣ 📂main
   ┃ ┃ ┃ ┃ ┗ 📂java
   ┃ ┃ ┃ ┃ ┃ ┗ 📂[package]
   ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📂generic
   ┃ ┃ ┃ ┗ 📂test
   ┃ ┃ ┃ ┃ ┗ 📂java
   ┃ ┃ ┃ ┃ ┃ ┗ 📂[package]
   ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📂generic
   ┃ ┃ ┗ 📜build.gradle
   ```

## Usage Example for Kafka Strimzi Consumer

```shell
gradle generateEntryPoint --type=kafkastrimzi 
gradle gep --type=kafkastrimzi
```

```shell
gradle generateEntryPoint --type=kafkastrimzi --name=myConsumer --topic-consumer=myTopic
gradle gep --type=kafkastrimzi --name=myConsumer --topic-consumer=myTopic
```

This will generate a specialized entry point for consuming Kafka messages using Strimzi, with custom parameters.

## Usage Example for MCP (Model Context Protocol)

The **`mcp`** entry point type generates a reactive MCP server with Tools, Resources, and Prompts capabilities, based on
Spring AI.

### Basic Command

```shell
gradle generateEntryPoint --type=mcp
gradle gep --type=mcp
```

### Available Parameters

| Parameter            | Values         | Default | Description                          |
|----------------------|----------------|---------|--------------------------------------|
| `--name`             | String         | `null`  | MCP Server Name                      |
| `--enable-tools`     | `true`/`false` | `true`  | Enable Tools                         |
| `--enable-resources` | `true`/`false` | `true`  | Enable Resources                     |
| `--enable-prompts`   | `true`/`false` | `true`  | Enable Prompts                       |
| `--enable-security`  | `true`/`false` | `true`  | Enable OAuth2/Entra ID Security      |
| `--enable-audit`     | `true`/`false` | `true`  | Enable Audit Logging (requires AOP)  |

### Usage Examples

```shell
# Generate with all capabilities enabled (default: includes security and audit)
gradle generateEntryPoint --type=mcp

# Only Tools
gradle generateEntryPoint --type=mcp --enable-tools=true --enable-resources=false --enable-prompts=false

# Only Resources
gradle generateEntryPoint --type=mcp --enable-tools=false --enable-resources=true --enable-prompts=false

# With custom name
gradle generateEntryPoint --type=mcp --name=BancolombiaAssistant

# Without security (development mode only)
gradle generateEntryPoint --type=mcp --enable-security=false

# Without audit logging
gradle generateEntryPoint --type=mcp --enable-audit=false
```

### Generated Structure

```bash
infrastructure/
└── entry-points/
    └── mcp-server/
        ├── build.gradle
        └── src/
            ├── main/java/[package]/mcp/
            │   ├── tools/
            │   │   ├── HealthTool.java
            │   │   └── ExampleTool.java
            │   ├── resources/
            │   │   ├── SystemInfoResource.java
            │   │   └── UserInfoResource.java
            │   ├── prompts/
            │   │   └── ExamplePrompt.java
            │   └── audit/                      # If audit enabled
            │       └── McpAuditAspect.java
            └── test/java/[package]/mcp/
                ├── tools/
                ├── resources/
                ├── prompts/
                └── audit/                      # If audit enabled
                    └── McpAuditAspectTest.java

applications/
└── app-service/
    └── src/
        ├── main/java/[package]/config/
        │   ├── McpCorsConfig.java
        │   └── McpSecurityConfig.java         # If security enabled
        └── test/java/[package]/config/
            └── McpSecurityConfigTest.java     # If security enabled
```

### Automatic Configuration

The command also automatically updates `application.yaml` with the MCP configuration:

```yaml
spring:
  ai:
    mcp:
      server:
        protocol: "STATELESS"
        name: "${spring.application.name}"
        version: "1.0.0"
        type: "ASYNC"
        instructions: |
          Reactive MCP Server with capabilities:
          - Tools: Executable tools
          - Resources: Access to system and user data
          - Prompts: Custom conversation templates
          
          Security: Authenticated via Entra ID (Bearer Token)
        streamable-http:
          mcp-endpoint: "/mcp/${spring.application.name}"
        capabilities:
          tool: true
          resource: true
          prompt: true
        request-timeout: "30s"
  # Security configuration (if --enable-security=true)
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://login.microsoftonline.com/${TENANT_ID}/v2.0
          client-id: ${CLIENT_ID}

jwt:
  issuers: "https://login.microsoftonline.com/${TENANT_ID}/v2.0,https://sts.windows.net/${TENANT_ID}/"  # Trusted issuers, kept if already defined
  json-exp-roles: /roles  # JSON path for role extraction

cors:
  allowed-origins: "http://localhost:6274"  # MCP Inspector, kept if already defined
```

`McpCorsConfig` only allows the origins listed in `cors.allowed-origins` (comma separated). Set the
origins of each environment there; wildcards are not used because credentials are allowed.

### Security and Audit Features

**By default, the MCP entry point is generated with security and audit enabled.**

#### Security (`McpSecurityConfig`)

When `--enable-security=true` (default), the generator creates a complete OAuth2/Entra ID security configuration:

- **OAuth2 Resource Server**: Validates JWT tokens from Entra ID or any other OIDC provider
- **Trusted Issuers (`jwt.issuers`)**: Only tokens from issuers listed in `jwt.issuers` are trusted. By default, it holds both the v2 and v1 issuers of `${TENANT_ID}`: `https://login.microsoftonline.com/${TENANT_ID}/v2.0,https://sts.windows.net/${TENANT_ID}/`. For B2C or any other OIDC provider, set `spring.security.oauth2.resourceserver.jwt.issuer-uri` and set `jwt.issuers` to its issuers as a single comma-separated value. Don't use a YAML list: `@Value` can't bind it, so no issuer would match and every token would be rejected
- **Accepted Audiences**: Validates exact audience (`aud`) matching only `<CLIENT_ID>` or `api://<CLIENT_ID>`. Tokens issued for a custom Application ID URI are rejected
- **Required `CLIENT_ID`**: `spring.security.oauth2.resourceserver.jwt.client-id` is required—if it is blank, every token is rejected
- **Existing values are kept**: running the generator again keeps `issuer-uri`, `client-id` and `jwt.issuers` if they are already defined
- **Role Extraction**: Extracts roles from JWT claims using configurable JSON path (`jwt.json-exp-roles`)
- **Method Security**: Enables `@PreAuthorize` annotations for RBAC. Generated example tools require `@PreAuthorize("hasRole('MCP_USER')")`—create the `MCP_USER` app role in the MCP server's app registration and assign it to the calling client, otherwise the tool call returns an error result with `Access Denied` (HTTP 401 is returned when the token is missing or invalid)
- **Public Endpoints**: Actuator health and info endpoints remain public
- **Access Denied Logging**: Explicitly logs security rejections with user and path details

#### Audit Logging (`McpAuditAspect`)

When `--enable-audit=true` (default), the generator creates an AOP aspect that automatically logs all MCP operations:

- **What is audited**: All calls to `@McpTool`, `@McpResource`, and `@McpPrompt` methods
- **Information logged**:
  - **Who**: Client ID extracted from JWT token (`appid`, `azp`, or `aud`). With `--enable-security=false`, it is always logged as `anonymous`
  - **What**: Class, method name, and number of arguments. Argument values are logged only at `DEBUG` level, with control and formatting characters such as line breaks and bidirectional overrides replaced, because clients may send tokens or personal data to the tools
  - **When**: Timestamp (automatic via logging framework)
  - **Result**: Success or failure. A failure is logged with the exception type; its message, which may repeat values the client sent, is logged only at `DEBUG`. A tool that throws before returning its `Mono` is logged as failed with client `unknown` (`anonymous` without security), because the security context is only available inside the reactive flow, and the exception is rethrown unchanged
  - **Performance**: Execution time in milliseconds
- **Reactive Support**: Integrates seamlessly with `Mono` return types
- **Security Context**: Extracts authentication details from `ReactiveSecurityContextHolder`

**Example audit log output:**
```
📊 [AUDIT] TOOL llamado por: a1b2c3d4-client-id | Método: ExampleTool.echo | Args count: 1
✅ [AUDIT] TOOL exitoso | Client: a1b2c3d4-client-id | Método: ExampleTool.echo | Tiempo: 45ms
```

### Component Development

#### Create a Tool

```java

@Component
public class CalculatorTool {
    @McpTool(name = "multiply", description = "Multiplies two numbers")
    public Mono<Integer> multiply(
            @McpToolParam(description = "First number", required = true) int a,
            @McpToolParam(description = "Second number", required = true) int b) {
        return Mono.just(a * b);
    }
}
```

#### Create a Resource

```java

@Component
public class ConfigResource {
    @McpResource(
            uri = "resource://config/app",
            name = "app-config",
            description = "Application configuration")
    public Mono<ReadResourceResult> getConfig() {
        return Mono.fromCallable(() -> {
            // Implementation
        });
    }
}
```

#### Create a Prompt

```java

@Component
public class SupportPrompt {
    @McpPrompt(
            name = "customer-support",
            description = "Generates a customer support prompt")
    public Mono<GetPromptResult> customerSupport(
            @McpArg(name = "issue", required = true) String issue) {
        return Mono.fromCallable(() -> {
            // Implementation
        });
    }
}
```

---

## Usage Example for Agent (Spring AI A2A)

The **`agent`** entry point type generates a full reactive **A2A (Agent-to-Agent)** skeleton based on Spring AI and
WebFlux. It exposes two standard A2A REST endpoints (`POST /message:send` and `GET /.well-known/agent-card.json`)
and optionally Kafka transport, using the **A2A protocol** with correlation and trace identifiers for observability.

The generated chat adapter is **mutually exclusive**:
- with `--agent-enable-mcp-client=true` the scaffold adds `mcp-client`
- with `--agent-enable-mcp-client=false` the scaffold adds `spring-ai-adapter`


### Basic Command

```shell
gradle generateEntryPoint --type=agent
gradle gep --type=agent
```

### Available Parameters

| Parameter                   | Values         | Default        | Description                                                  |
|-----------------------------|----------------|----------------|--------------------------------------------------------------|
| `--name`                    | String         | project name   | Agent name (used in `spring.application.name`)               |
| `--agent-enable-security`   | `true`/`false` | `true`         | Enable OAuth2/JWT inbound security and scoped MCP client credentials |
| `--agent-enable-kafka`      | `true`/`false` | `true`         | Add Kafka consumer + producer transport                      |
| `--agent-enable-mcp-client` | `true`/`false` | `true`         | Add `mcp-client` instead of `spring-ai-adapter` for tool use |
| `--agent-role`              | `collaborative`/`supervisor`/`hybrid` | `collaborative` | Set the role of the agent determining REST exposure and adapters |

### Usage Examples

```shell
# Full collaborative agent: REST + Kafka + MCP client (Default behavior)
gradle generateEntryPoint --type=agent --name=my-agent --agent-role=collaborative

# Supervisor agent: REST + Kafka + spring-ai-adapter (Exposes business REST endpoint)
gradle generateEntryPoint --type=agent --name=my-agent --agent-role=supervisor

# Hybrid agent: Combines both collaborative and supervisor capabilities
gradle generateEntryPoint --type=agent --name=my-agent --agent-role=hybrid

# Minimal REST-only collaborative agent without async transport and without MCP
# Generates spring-ai-adapter as the ChatGateway implementation
gradle generateEntryPoint --type=agent --name=my-agent --agent-role=collaborative --agent-enable-kafka=false --agent-enable-mcp-client=false
```

#### Agent Security (`--agent-enable-security`)

By default (`--agent-enable-security=true`), the generator creates inbound JWT validation (`AgentSecurityConfig`) and outbound OAuth2 `client_credentials` authentication (`McpClientOAuth2Config`) scoped exclusively to the MCP client:

- **Inbound JWT Validation (`AgentSecurityConfig`)**: Validates tokens against `jwt.issuers` (defaulting to Entra ID v2 and v1 issuers of `${TENANT_ID}`) and enforces exact audience (`aud`) matching against `<CLIENT_ID>` or `api://<CLIENT_ID>`. Discovery endpoints (`GET /.well-known/agent-card.json`, `GET /.well-known/agent.json`, `GET /card`) and `/actuator/health/**` (including the Kubernetes `liveness` and `readiness` groups) remain public, while A2A endpoints (`POST /`, `POST /message:send`, `POST /api/usecase/path`) require authentication. CORS preflight requests from the origins in `cors.allowed-origins` (comma separated) are answered before authentication, so browsers can call the agent.
- **Agent Card `securitySchemes` & `securityRequirements`**: Populates `bearerAuth` (`httpAuthSecurityScheme`) and `securityRequirements` in the generated `AgentCard` when security is enabled.
- **Outbound MCP Client Security (`McpClientOAuth2Config`)**: Configures a `McpClientCustomizer<WebClientStreamableHttpTransport.Builder>` that gives the `mcp-server-1` connection a clone of Spring Boot's `WebClient.Builder` with an `ExchangeFilterFunction` (`client_credentials` grant). Bearer tokens are attached only to requests to that MCP server, other MCP connections are left unchanged, and the global `WebClient.Builder` is not modified. If the `mcp-client` registration cannot be authorized, the MCP call fails with `Could not authorize the 'mcp-client' registration`.
- **Required Environment Variables**:
  - `TENANT_ID`: Identity provider tenant ID (for Entra ID issuer and token URIs)
  - `CLIENT_ID`: Expected audience (`aud`) for incoming tokens to the agent
  - `MCP_CLIENT_ID`: OAuth2 client ID used by the agent to call the MCP server (defaults to `${CLIENT_ID}`)
  - `MCP_CLIENT_SECRET`: OAuth2 client secret for the `client_credentials` grant
  - `MCP_SERVER_CLIENT_ID`: Target MCP server client ID used in the default scope (`api://${MCP_SERVER_CLIENT_ID}/.default`)
  - `MCP_CLIENT_SCOPE` (optional): Scope requested for the MCP server token. Set it when the MCP server's Application ID URI is not `api://<MCP_SERVER_CLIENT_ID>`, as `<Application ID URI>/.default`
  - `MCP_SERVER_URL` & `MCP_SERVER_ENDPOINT`: MCP server base URL (default `http://localhost:8080`) and streamable HTTP path (default `/mcp/mcp-server`). Note that `MCP_SERVER_ENDPOINT` must be `/mcp/<MCP server name>`, because the generated MCP server listens on `/mcp/<its spring.application.name>` (the default `/mcp/mcp-server` only matches an MCP server named `mcp-server`)
- **MCP Server App Role (`MCP_USER`)**: The generated MCP server's example tools require the `MCP_USER` app role—assign that application permission (app role) of the MCP server's app registration to the agent's app registration and grant admin consent, otherwise tool calls return an error result with `Access Denied`
- **Local Development Without Security**: To skip security setup during local development, generate the agent with `--agent-enable-security=false`:



```bash
gradle generateEntryPoint --type=agent --name=my-agent --agent-enable-security=false
```


### Generated Structure

```bash
domain/
├── model/src/main/java/[package]/model/
│   ├── a2a/
│   │   ├── SendMessageRequest.java   # Inbound A2A request envelope
│   │   ├── SendMessageResponse.java  # Outbound A2A response envelope
│   │   ├── Message.java              # Message content (role + content)
│   │   ├── Task.java                 # Task result with status and timing
│   │   ├── Error.java                # Structured error model
│   │   └── AgentCard.java            # Agent metadata for /.well-known/agent-card.json
│   └── chat/gateways/
│       ├── ChatGateway.java          # Port: send prompt → LLM → Mono<String>
│       └── AgentResponseGateway.java # Port: publish response to Kafka
└── usecase/src/main/java/[package]/usecase/
    └── AgentChatUseCase.java         # Core logic: LLM call + response routing

infrastructure/
├── entry-points/
│   └── reactive-web/
│       ├── build.gradle
│       └── src/
│           ├── main/java/[package]/api/
│           │   ├── Handler.java              # Handles POST /message:send
│           │   ├── RouterRest.java           # Routes: /message:send + /.well-known/agent-card.json
│           │   └── config/
│           │       ├── CorsConfig.java
│           │       ├── JacksonConfig.java     # JsonMapper bean (Jackson 3)
│           │       └── SecurityHeadersConfig.java
│           └── test/java/[package]/api/
│               ├── HandlerTest.java
│               └── RouterRestTest.java
└── driven-adapters/
    ├── mcp-client/                           # Generated when --agent-enable-mcp-client=true
    │   ├── build.gradle
    │   └── src/main/java/[package]/mcpclient/adapter/
    │       └── ChatGatewayAdapter.java
    └── spring-ai-adapter/                    # Generated when --agent-enable-mcp-client=false
        ├── build.gradle
        └── src/main/java/[package]/chat/
            └── SpringAiChatAdapter.java

# If --agent-enable-kafka=true:
infrastructure/
├── entry-points/
│   └── reactive-web/src/main/java/[package]/kafka/
│       ├── consumer/
│       │   ├── KafkaConsumer.java
│       │   └── config/
│       │       └── KafkaConfig.java
│       └── producer/
│           ├── KafkaProducerAdapter.java
│           └── config/
│               └── KafkaProducerConfig.java
```

### Automatic Configuration

The command automatically updates `application.yaml`:

```yaml
spring:
  application:
    name: "my-agent"
  ai:
    openai:
      api-key: "${LLM_API_KEY:lm-studio}"
      base-url: "${LLM_URL:http://localhost:1234}"
      chat:
        options:
          model: "${LLM_MODEL:local-model}"
          temperature: "0.0"
    # If --agent-enable-mcp-client=true
    mcp:
      client:
        streamable-http:
          connections:
            mcp-server-1:
              url: "${MCP_SERVER_URL:http://localhost:8080}"
              endpoint: "${MCP_SERVER_ENDPOINT:/mcp/mcp-server}"

# If --agent-enable-kafka=true:
adapters:
  kafka:
    consumer:
      topic: "${KAFKA_CONSUMER_TOPIC:ms_test-commands}"
    producer:
      topic: "${KAFKA_PRODUCER_TOPIC:ms_test-responses}"

agent:
  system-prompt: "You are a specialised agent called 'my-agent'. Use available MCP tools. Respond in JSON."

cors:
  allowed-origins: "${CORS_ALLOWED_ORIGINS:http://localhost:4200}"
```


---

## Usage Example for gRPC Server

The **`grpc`** entry point type generates a gRPC server module using the official [Spring gRPC](https://docs.spring.io/spring-grpc/reference/) integration (`spring-boot-starter-grpc-server`). It includes Protocol Buffers configuration, a sample service implementation, and error mapping.

### Basic Command

```shell
gradle generateEntryPoint --type=grpc
gradle gep --type=grpc
```

### Generated Structure

```bash
infrastructure/
└── entry-points/
    └── grpc/
        ├── build.gradle
        └── src/
            ├── main/
            │   ├── java/[package]/grpc/
            │   │   ├── GrpcServerEntryPoint.java
            │   │   └── mapper/
            │   │       └── ErrorMapper.java
            │   └── proto/
            │       └── service.proto
            └── test/java/[package]/grpc/
                └── GrpcServerEntryPointTest.java
```

### Automatic Configuration

The command automatically updates `application.yaml` with gRPC server configuration:

```yaml
spring:
  grpc:
    server:
      port: ${GRPC_SERVER_PORT:9090}
```

### Dependencies

The generated module includes:

| Dependency | Description |
|------------|-------------|
| `spring-boot-starter-grpc-server` | Official Spring Boot integration for gRPC |
| `grpc-services` | gRPC services (health, reflection) |
| `spring-grpc-test` | Spring gRPC testing utilities |
| `protobuf-gradle-plugin` | Gradle plugin for proto compilation |

### Proto File

The generated `service.proto` includes a sample service with two RPCs:

```protobuf
syntax = "proto3";

package grpc;

import "google/protobuf/empty.proto";

option java_multiple_files = true;
option java_package = "co.com.bancolombia.grpc";

service CustomService {
  rpc getById(Request) returns (Response);
  rpc health(google.protobuf.Empty) returns (HealthResponse);
}

message Request {
  string id = 1;
}

message Response {
  string id = 1;
  string message = 2;
}

message HealthResponse {
  string status = 1;
}
```

### Compiling Proto Files

After generating the entry point, compile the proto files to generate Java classes:

```shell
# Generate Java classes from proto files
./gradlew :grpc:generateProto

# Compile the module
./gradlew :grpc:compileJava
```

### Customization

1. **Modify the service definition**: Edit `service.proto` with your own messages and RPCs
2. **Implement business logic**: Inject use cases into `GrpcServerEntryPoint` and implement your methods
3. **Map domain exceptions**: Add custom exception mappings in `ErrorMapper`

### Example: Adding a New RPC

1. Add the RPC definition in `service.proto`:

```protobuf
service CustomService {
  rpc createUser(CreateUserRequest) returns (CreateUserResponse);
}

message CreateUserRequest {
  string name = 1;
  string email = 2;
}

message CreateUserResponse {
  string id = 1;
  string status = 2;
}
```

2. Regenerate and implement in `GrpcServerEntryPoint.java`:

```java
@Override
public void createUser(CreateUserRequest request, StreamObserver<CreateUserResponse>responseObserver) {
    try {
        // Call your use case
        var result = createUserUseCase.execute(request.getName(), request.getEmail());
        
        CreateUserResponse response = CreateUserResponse.newBuilder()
                .setId(result.getId())
                .setStatus("CREATED")
                .build();
        
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    } catch (Exception e) {
        responseObserver.onError(errorMapper.map(e));
    }
}
```
