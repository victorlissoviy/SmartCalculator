# Calculator server

Start the Spring Boot server from the project root:

```shell
./gradlew :server:bootRun
```

## Docker

Build the image from the repository root so the calculator library is available in the build context, then run the server:

```shell
docker build -f server/Dockerfile -t smart-server .
docker run --rm -p 8080:8080 smart-server
```

Send a JSON request to `POST http://localhost:8080/api/calculations` with an operation and two operands. Each operand is a string containing an integer, decimal, or fraction:

```json
{
  "operation": "ADD",
  "left": "1/2",
  "right": "0.25"
}
```

Supported operations are `ADD`, `SUBTRACT`, `MULTIPLY`, and `DIVIDE`. The response contains the exact result as an integer or reduced fraction string, for example `{"result":"3/4"}`. Missing fields, malformed operands, zero denominators, and division by zero return `400 Bad Request`.