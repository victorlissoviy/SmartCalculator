# Калькулятор раціональних чисел

Проєкт містить бібліотеку для точних арифметичних обчислень із раціональними числами, REST API на Spring Boot і вебінтерфейс на Angular. Числа можна вводити як цілі, десяткові або звичайні дроби; результат повертається без втрати точності у вигляді цілого числа чи скороченого дробу.

## Структура проєкту

| Модуль | Призначення |
| --- | --- |
| `calculator` | Бібліотека на чистій Java для цілочисельної та точної раціональної арифметики. Не має зовнішніх залежностей. |
| `calculator-tests` | Окремий Gradle-модуль із тестами бібліотеки `calculator`. |
| `server` | Spring Boot REST API: приймає запити, передає обчислення бібліотеці та повертає результат. |
| `frontend` | Angular вебінтерфейс; запити до API надсилаються через сервіс і dev proxy. |

Gradle-модулі оголошено в `settings.gradle.kts`. Gradle Wrapper зберігається в корені репозиторію.

## Вимоги

- Java 25 для запуску Gradle та сервера.
- Node.js 26 і npm 12 для локального запуску frontend.
- Docker із Docker Compose plugin — лише для запуску в контейнерах.

## Локальний запуск

Запустіть сервер із кореня проєкту:

```shell
./gradlew :server:bootRun
```

В іншому терміналі запустіть frontend:

```shell
cd frontend
npm ci
npm start
```

Вебінтерфейс буде доступний за адресою `http://localhost:4200`. Angular dev server проксуватиме запити `/api` до сервера на `http://localhost:8080`.

## Запуск у Docker

З кореня репозиторію зберіть і запустіть сервер та frontend:

```shell
docker compose up --build
```

Відкрийте `http://localhost:4200`. API також доступний напряму на `http://localhost:8080`. Зупинити контейнери можна командою:

```shell
docker compose down
```

## Перевірки

Запустити збірку та тести Gradle-модулів із кореня:

```shell
./gradlew --no-daemon build
```

Запустити тести й production-збірку frontend із каталогу `frontend`:

```shell
npm test -- --watch=false
npm run build
```

## REST API

`POST /api/calculations` приймає операцію та два рядки-операнди. Підтримуються операції `ADD`, `SUBTRACT`, `MULTIPLY` і `DIVIDE`; операнди можуть бути цілими числами, десятковими дробами або дробами на кшталт `3/4`.

Приклад запиту:

```shell
curl -X POST http://localhost:8080/api/calculations \
  -H 'Content-Type: application/json' \
  -d '{"operation":"ADD","left":"1/2","right":"0.25"}'
```

Відповідь:

```json
{"result":"3/4"}
```

Некоректні операнди, відсутні обов’язкові поля, нульовий знаменник і ділення на нуль повертають `400 Bad Request`.