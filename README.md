# Book Library - CRUD Application

REST API приложение для управления авторами и книгами, построенное на Spring Boot 3.x и Java 21.

## Технологический стек

- **Java 21**
- **Spring Boot 3.2.0**
  - Spring Data JPA
  - Spring Web
  - Spring Validation
- **PostgreSQL 16**
- **Liquibase** - миграции базы данных
- **Lombok** - уменьшение boilerplate кода
- **MapStruct 1.5.5** - маппинг между Entity и DTO
- **Springdoc OpenAPI 3** - документация API (Swagger)
- **Maven** - сборка проекта
- **Docker & Docker Compose** - контейнеризация

## Структура проекта

```
cruding/
├── src/
│   └── main/
│       ├── java/com/example/booklibrary/
│       │   ├── config/          # Конфигурация (Swagger)
│       │   ├── controller/      # REST контроллеры
│       │   ├── service/         # Бизнес-логика
│       │   ├── repository/      # Data Access Layer
│       │   ├── entity/          # JPA Entity
│       │   ├── dto/             # Data Transfer Objects
│       │   ├── mapper/          # MapStruct мапперы
│       │   ├── exception/       # Обработка исключений
│       │   └── BookLibraryApplication.java
│       └── resources/
│           ├── application.yml
│           └── db/changelog/    # Liquibase миграции
│               ├── db.changelog-master.yaml
│               └── changes/
│                   ├── 001-create-authors-table.yaml
│                   ├── 002-create-books-table.yaml
│                   └── 003-insert-test-data.yaml
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

## Сущности

### Author (Автор)
- `id` - уникальный идентификатор
- `firstName` - имя
- `lastName` - фамилия
- `birthDate` - дата рождения
- `nationality` - национальность
- `biography` - биография
- `books` - список книг автора

### Book (Книга)
- `id` - уникальный идентификатор
- `title` - название
- `isbn` - ISBN номер (уникальный)
- `publicationDate` - дата публикации
- `genre` - жанр
- `description` - описание
- `pageCount` - количество страниц
- `author` - автор книги (связь Many-to-One)

## API Endpoints

### Authors

| Метод  | Endpoint                                    | Описание                           |
| ------ | ------------------------------------------- | ---------------------------------- |
| GET    | `/api/v1/authors`                           | Получить всех авторов              |
| GET    | `/api/v1/authors/{id}`                      | Получить автора по ID              |
| GET    | `/api/v1/authors/search?lastName={name}`    | Поиск авторов по фамилии           |
| GET    | `/api/v1/authors/nationality/{nationality}` | Получить авторов по национальности |
| POST   | `/api/v1/authors`                           | Создать автора                     |
| PUT    | `/api/v1/authors/{id}`                      | Обновить автора                    |
| DELETE | `/api/v1/authors/{id}`                      | Удалить автора                     |

### Books

| Метод  | Endpoint                             | Описание                 |
| ------ | ------------------------------------ | ------------------------ |
| GET    | `/api/v1/books`                      | Получить все книги       |
| GET    | `/api/v1/books/{id}`                 | Получить книгу по ID     |
| GET    | `/api/v1/books/author/{authorId}`    | Получить книги по автору |
| GET    | `/api/v1/books/search?title={title}` | Поиск книг по названию   |
| GET    | `/api/v1/books/genre/{genre}`        | Получить книги по жанру  |
| GET    | `/api/v1/books/isbn/{isbn}`          | Получить книгу по ISBN   |
| POST   | `/api/v1/books`                      | Создать книгу            |
| PUT    | `/api/v1/books/{id}`                 | Обновить книгу           |
| DELETE | `/api/v1/books/{id}`                 | Удалить книгу            |

## Запуск приложения

### Предварительные требования

- Docker
- Docker Compose

### Запуск с Docker Compose

1. Клонируйте репозиторий:
```bash
git clone <repository-url>
cd cruding
```

2. Запустите приложение:
```bash
docker-compose up --build
```

Приложение будет доступно по адресу: `http://localhost:8080`

3. Остановка приложения:
```bash
docker-compose down
```

4. Остановка с удалением volumes (данных):
```bash
docker-compose down -v
```

### Локальный запуск (без Docker)

1. Убедитесь, что PostgreSQL запущен и доступен
2. Обновите настройки подключения в `application.yml`
3. Соберите и запустите:
```bash
mvn clean install
mvn spring-boot:run
```

## Swagger UI

После запуска приложения, документация API доступна по адресу:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

## Примеры запросов

### Создание автора

```bash
curl -X POST http://localhost:8080/api/v1/authors \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Ernest",
    "lastName": "Hemingway",
    "birthDate": "1899-07-21",
    "nationality": "American",
    "biography": "American novelist and short story writer"
  }'
```

### Создание книги

```bash
curl -X POST http://localhost:8080/api/v1/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "The Old Man and the Sea",
    "isbn": "9780684801223",
    "publicationDate": "1952-09-01",
    "genre": "Fiction",
    "description": "Story of a fisherman and his battle with a giant marlin",
    "pageCount": 127,
    "authorId": 1
  }'
```

### Получение всех авторов

```bash
curl http://localhost:8080/api/v1/authors
```

### Получение книг автора

```bash
curl http://localhost:8080/api/v1/books/author/1
```

## Особенности реализации

### Best Practices

- ✅ **RESTful API Design** - правильное использование HTTP методов и статус кодов
- ✅ **DTO Pattern** - разделение Entity и DTO для безопасности и гибкости
- ✅ **MapStruct** - автоматический маппинг между Entity и DTO
- ✅ **Constructor Injection** - лучшая практика для DI
- ✅ **Exception Handling** - глобальная обработка исключений через @RestControllerAdvice
- ✅ **Validation** - валидация данных с использованием Bean Validation
- ✅ **API Documentation** - полная документация с Swagger/OpenAPI
- ✅ **Logging** - логирование с SLF4J/Logback
- ✅ **Transactional Management** - правильное использование @Transactional

### Архитектура

Приложение следует слоеной архитектуре:

1. **Controller Layer** - обработка HTTP запросов
2. **Service Layer** - бизнес-логика
3. **Repository Layer** - доступ к данным
4. **Entity Layer** - модели данных
5. **DTO Layer** - объекты для передачи данных
6. **Mapper Layer** - преобразование между Entity и DTO

### Обработка ошибок

- `404 Not Found` - ресурс не найден
- `409 Conflict` - дублирование ресурса (ISBN, имя автора)
- `400 Bad Request` - ошибки валидации
- `500 Internal Server Error` - внутренние ошибки сервера

## База данных

### Подключение

- **Host**: localhost (или postgres в Docker)
- **Port**: 5432
- **Database**: library_db
- **Username**: postgres
- **Password**: postgres

### Схема управляется через Liquibase

Миграции находятся в `src/main/resources/db/changelog/`:
- `001-create-authors-table.yaml` - создание таблицы авторов
- `002-create-books-table.yaml` - создание таблицы книг с индексами
- `003-insert-test-data.yaml` - тестовые данные (5 авторов, 11 книг)

**Тестовые данные включают:**
- Ernest Hemingway (3 книги: The Old Man and the Sea, A Farewell to Arms, For Whom the Bell Tolls)
- Fyodor Dostoevsky (2 книги: Crime and Punishment, The Brothers Karamazov)
- Jane Austen (2 книги: Pride and Prejudice, Sense and Sensibility)
- Gabriel García Márquez (2 книги: One Hundred Years of Solitude, Love in the Time of Cholera)
- Leo Tolstoy (2 книги: War and Peace, Anna Karenina)

## Разработка

### Сборка проекта

```bash
mvn clean install
```

### Запуск тестов

```bash
mvn test
```

### Создание JAR файла

```bash
mvn clean package
```

## Docker

### Сборка образа

```bash
docker build -t book-library:latest .
```

### Запуск контейнера

```bash
docker run -p 8080:8080 \
  -e DB_HOST=host.docker.internal \
  -e DB_PORT=5432 \
  -e DB_NAME=library_db \
  -e DB_USER=postgres \
  -e DB_PASSWORD=postgres \
  book-library:latest
```

## Лицензия

MIT License

## Контакты

support@booklibrary.com
