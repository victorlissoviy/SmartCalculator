# Інтерфейс калькулятора

Окремий Angular-застосунок для обчислень через Spring API. Потрібні Node.js та npm.

## Запуск у Docker

З кореня репозиторію запустіть frontend і сервер разом:

```shell
docker compose up --build
```

Відкрийте `http://localhost:4200`. Nginx проксуватиме запити `/api` до сервісу `server`; API також доступний напряму на `http://localhost:8080`. Для зупинки контейнерів виконайте `docker compose down`.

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

Інтерфейс надсилає `POST /api/calculations` з операцією `ADD`, `SUBTRACT`, `MULTIPLY` або `DIVIDE`. Операнди можна вводити як цілі числа, десяткові дроби або звичайні дроби, наприклад `0.75` чи `3/4`; результати відображаються точно у скороченому вигляді.

## Перевірка

```shell
npm test -- --watch=false
npm run build
```