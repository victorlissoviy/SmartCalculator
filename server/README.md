# Calculator server

Start the Spring Boot server from the project root:

```shell
./gradlew :server:bootRun
```

Send a JSON request to `POST http://localhost:8080/api/calculations` with an operation and two integer operands:

```json
{
  "operation": "ADD",
  "left": 3,
  "right": 4
}
```

Supported operations are `ADD`, `SUBTRACT`, `MULTIPLY`, and `DIVIDE`. The response is JSON containing the integer result, for example `{"result":7}`. Division uses Java integer division. Missing request fields and division by zero return `400 Bad Request`.