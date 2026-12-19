# Інтерфейс калькулятора

Окремий Angular-застосунок для обчислень через Spring API. Потрібні Node.js та npm.

## Запуск

Спочатку запустіть сервер з кореня репозиторію:

```shell
./gradlew :server:bootRun
```

В іншому терміналі запустіть інтерфейс:

```shell
cd frontend
npm ci
npm start
```

Відкрийте `http://localhost:4200`. Dev server проксуватиме запити `/api` до `http://localhost:8080`.

Інтерфейс надсилає `POST /api/calculations` з операцією `ADD`, `SUBTRACT`, `MULTIPLY` або `DIVIDE` та цілими операндами.

## Перевірка

```shell
npm test -- --watch=false
npm run build
```