# Stock Trading Unary gRPC Client

A Spring Boot gRPC client application that communicates with a stock trading server using Protocol Buffers and gRPC unary RPC calls.

## Overview

This project demonstrates a gRPC client implementation using Spring Boot's gRPC client starter. It connects to a stock trading server to retrieve real-time stock prices for given stock symbols.

## Features

- **Unary gRPC Communication**: Uses unary RPC pattern for request-response communication
- **Spring Boot Integration**: Built with Spring Boot 4.1.0 and Spring gRPC client starter
- **Protocol Buffers**: Uses protobuf for efficient serialization
- **Configurable**: Server address and port configurable via `application.yaml`
- **Auto-generated Stubs**: gRPC stubs automatically generated from protobuf definitions

## Technology Stack

- **Java**: 25
- **Spring Boot**: 4.1.0
- **Spring gRPC Client**: 1.1.0
- **gRPC**: 1.80.0
- **Protocol Buffers**: 4.34.2
- **Build Tool**: Gradle 8.x
- **Protobuf Plugin**: 0.9.6

## Prerequisites

- Java 25 or higher
- Gradle 8.x (or use the included Gradle wrapper)
- A running gRPC stock trading server on port 9090

## Project Structure

```
stock-trading-unary-client/
├── src/
│   ├── main/
│   │   ├── java/com/rishabhtech/
│   │   │   ├── StockTradingUnaryClientApplication.java  # Main application class
│   │   │   └── service/
│   │   │       └── StockServiceClient.java               # gRPC client service
│   │   ├── proto/
│   │   │   └── stock_trading.proto                       # Protocol buffer definition
│   │   └── resources/
│   │       └── application.yaml                          # Application configuration
│   └── test/
│       └── java/com/rishabhtech/
│           └── StockTradingUnaryClientApplicationTests.java
├── build.gradle                                          # Gradle build configuration
├── settings.gradle                                        # Gradle settings
└── README.md                                             # This file
```

## Configuration

### Application Configuration (`application.yaml`)

```yaml
spring:
  application:
    name: stock-trading-unary-client
  grpc:
    client:
      channel:
        stock-trader-server:
          target: "static://localhost:9090"
```

### Configuration Properties

- `spring.application.name`: Application name
- `spring.grpc.client.channel.stock-trader-server.target`: gRPC server address
  - Format: `static://<host>:<port>`
  - Default: `static://localhost:9090`

## Protocol Buffer Definition

The gRPC service is defined in `src/main/proto/stock_trading.proto`:

```protobuf
syntax = "proto3";
option java_multiple_files=true;
option java_package="com.rishabhtech.grpc.stock_trading";
option java_outer_classname="StockTradingProto";
package stock_trading;

service StockTradingService {
  rpc getStockPrice(StockRequest) returns (StockResponse);
}

message StockRequest{
  string stock_symbol=1;
}

message StockResponse{
  string stock_symbol=1;
  double price=2;
  string timestamp=3;
}
```

### RPC Methods

| Method | Request Type | Response Type | Description |
|--------|--------------|---------------|-------------|
| `getStockPrice` | `StockRequest` | `StockResponse` | Retrieves current stock price for a given symbol |

### Message Types

#### StockRequest
- `stock_symbol` (string): Stock symbol (e.g., "AAPL", "GOOGL")

#### StockResponse
- `stock_symbol` (string): Stock symbol
- `price` (double): Current stock price
- `timestamp` (string): Timestamp of the price data

## Installation & Setup

### Clone the Repository

```bash
git clone <repository-url>
cd stock-trading-unary-client
```

### Build the Project

```bash
./gradlew clean build
```

Or on Windows:

```bash
gradlew.bat clean build
```

## Running the Application

### Using Gradle

```bash
./gradlew bootRun
```

Or on Windows:

```bash
gradlew.bat bootRun
```

### Using JAR

```bash
./gradlew build
java -jar build/libs/stock-trading-unary-client-0.0.1-SNAPSHOT.jar
```

### Expected Output

When the application starts successfully, it will:

1. Start the Spring Boot application
2. Connect to the gRPC server at `localhost:9090`
3. Call `getStockPrice("AAPL")`
4. Print the response:

```
Stock Symbol: AAPL
Price: 175.5
Timestamp: 2026-08-07T17:09:39.281945
```

## Usage

### Using the StockServiceClient

The `StockServiceClient` can be injected into any Spring component:

```java
@Service
public class MyService {
    
    private final StockServiceClient stockServiceClient;
    
    public MyService(StockServiceClient stockServiceClient) {
        this.stockServiceClient = stockServiceClient;
    }
    
    public void getStockPrice() {
        StockResponse response = stockServiceClient.getStockPrice("AAPL");
        System.out.println("Price: " + response.getPrice());
    }
}
```

### Example: CommandLineRunner

The main application includes a `CommandLineRunner` that demonstrates usage:

```java
@Bean
CommandLineRunner runner(StockServiceClient stockServiceClient) {
    return args -> {
        var response = stockServiceClient.getStockPrice("AAPL");
        System.out.println("Stock Symbol: " + response.getStockSymbol());
        System.out.println("Price: " + response.getPrice());
        System.out.println("Timestamp: " + response.getTimestamp());
    };
}
```

## Development

### Adding New RPC Methods

1. Update the protobuf definition in `src/main/proto/stock_trading.proto`
2. Run `./gradlew build` to regenerate the gRPC stubs
3. Add the new method in `StockServiceClient.java`

### Changing Server Configuration

To connect to a different server, update `application.yaml`:

```yaml
spring:
  grpc:
    client:
      channel:
        stock-trader-server:
          target: "static://<new-host>:<new-port>"
```

## Troubleshooting

### NOTE: IDE Autowiring Warning

You may see a compile-time warning in your IDE:
```
Could not autowire. No beans of 'StockTradingServiceBlockingStub' type found.
```

**This is a false positive warning and can be safely ignored.**

**Reason**: The IDE performs static analysis and cannot detect that Spring's `@ImportGrpcClients` annotation dynamically creates the `StockTradingServiceBlockingStub` bean at runtime based on the configuration in `application.yaml`. The bean is created by Spring's gRPC client auto-configuration when the application starts, not at compile time. The application will run successfully despite this IDE warning.

### Connection Refused

If you see `UNAVAILABLE: Connection refused`:

- Ensure the gRPC server is running
- Verify the server address in `application.yaml` is correct
- Check firewall settings

### UnknownHostException

If you see `Unable to resolve host`:

- Verify the host name in `application.yaml`
- Use `static://` prefix for static addresses
- Ensure DNS resolution is working for dynamic hostnames

### Build Errors

If you encounter build errors:

- Ensure Java 25 is installed and configured
- Run `./gradlew clean build` to clear the build cache
- Verify protobuf plugin is correctly configured

## Testing

Run tests using:

```bash
./gradlew test
```

## License

This project is licensed under the MIT License.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.
