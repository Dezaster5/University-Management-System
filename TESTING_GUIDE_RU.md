# Polnaya instruktsiya po proverke University Management System

Этот файл нужен для полной проверки всех возможностей проекта перед сдачей и во время защиты.

## 1. Что именно нужно показать

В проекте важно проверить:

1. Запуск приложения без ошибок.
2. Работа Swagger UI.
3. Автоматическую загрузку seed-данных.
4. Связь `Student -> StudentProfile` как `One-to-One`.
5. Связь `Student <-> Course` как `Many-to-Many`.
6. Связь `Course -> Lesson` как `One-to-Many`.
7. Каскадное сохранение профиля при создании студента.
8. Каскадное сохранение уроков при создании курса.
9. Корректное добавление студента в курс с обновлением обеих сторон связи.
10. Корректное удаление студента без удаления курсов.
11. Валидацию входных данных.
12. Обработку ошибок `400`, `404`, `409`.
13. Красивый формат ответа API через общий wrapper.

## 2. Рекомендуемый способ проверки

Самый удобный вариант для защиты:

1. Запустить проект через Docker Compose.
2. Открыть Swagger UI.
3. Прогнать основные endpoint-ы через Swagger.
4. Открыть Adminer и показать таблицы базы данных.

Этот сценарий выглядит профессионально и дает "wow effect", потому что ты показываешь и API, и базу, и контейнеризацию.

## 3. Запуск проекта

### Вариант A. Через Docker Compose

Если хочешь получить чистое состояние базы и предсказуемые ID, сначала выполни:

```bash
docker compose down -v
```

Потом запусти проект:

```bash
docker compose up --build
```

После запуска будут доступны:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Adminer: `http://localhost:8081`
- PostgreSQL: `localhost:5432`

Данные для входа в Adminer:

- System: `PostgreSQL`
- Server: `postgres`
- Username: `postgres`
- Password: `postgres`
- Database: `university_management`

### Вариант B. Локально через H2

Запуск:

```bash
mvn spring-boot:run
```

После запуска будут доступны:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console`

Параметры H2:

- JDBC URL: `jdbc:h2:mem:umsdb`
- Username: `sa`
- Password: оставить пустым

## 4. Что должно появиться автоматически после старта

Приложение загружает seed-данные:

- 2 студента
- 2 курса
- 4 урока
- связи между студентами и курсами

Если база новая, обычно можно ожидать:

- Student `1` = Amina Suleimen
- Student `2` = Daniel Walker
- Course `1` = Advanced Java Programming
- Course `2` = Database Systems

Если ты запускаешь PostgreSQL не с нуля, ID могут быть другими. Поэтому для защиты лучше использовать:

```bash
docker compose down -v
docker compose up --build
```

## 5. Быстрый demo-сценарий для преподавателя

Это лучший короткий сценарий на 5-7 минут:

1. Открыть Swagger UI.
2. Выполнить `GET /students/1`.
3. Выполнить `GET /courses/2`.
4. Создать нового студента через `POST /students`.
5. Создать новый курс с уроками через `POST /courses`.
6. Назначить студента на курс через `POST /students/{studentId}/courses/{courseId}`.
7. Добавить новый урок в курс через `POST /courses/{courseId}/lessons`.
8. Удалить студента через `DELETE /students/{id}`.
9. Снова открыть курс и показать, что курс остался, а студент удален.
10. Открыть Adminer или H2 Console и показать таблицы.

## 6. Полная проверка всех endpoint-ов

## 6.1 Проверка seed-данных

### Запрос 1. Получить студента

Endpoint:

```http
GET /students/1
```

Что проверить:

- ответ `200 OK`
- поле `success = true`
- у студента есть `profile`
- у студента есть список `courses`
- `enrolledCoursesCount` больше 0

Что это доказывает:

- работает `Student -> StudentProfile`
- работает `Student <-> Course`
- DTO корректно собирается

### Запрос 2. Получить курс

Endpoint:

```http
GET /courses/2
```

Что проверить:

- ответ `200 OK`
- у курса есть `students`
- у курса есть `lessons`
- `lessonCount` больше 0

Что это доказывает:

- работает `Course -> Lesson`
- работает обратная сторона `Student <-> Course`

## 6.2 Проверка создания студента вместе с профилем

### Запрос 3. Создать нового студента

Endpoint:

```http
POST /students
```

Body:

```json
{
  "firstName": "Aruzhan",
  "lastName": "Bekova",
  "email": "aruzhan.bekova@example.com",
  "profile": {
    "address": "78 Central Campus Road, Astana",
    "phone": "+7-777-555-7788",
    "birthDate": "2004-02-11"
  }
}
```

Что проверить:

- ответ `201 Created`
- в `data` есть `id`
- в `data.profile` тоже есть `id`
- `courses` пока пустой список

Что это доказывает:

- профиль сохраняется автоматически вместе со студентом
- каскад `Student -> StudentProfile` работает правильно
- валидация и формат ответа работают

## 6.3 Проверка создания курса вместе с уроками

### Запрос 4. Создать новый курс

Endpoint:

```http
POST /courses
```

Body:

```json
{
  "title": "Software Engineering",
  "credits": 6,
  "lessons": [
    {
      "topic": "Requirements Engineering",
      "duration": 90
    },
    {
      "topic": "System Design Fundamentals",
      "duration": 110
    }
  ]
}
```

Что проверить:

- ответ `201 Created`
- у курса есть `id`
- в `lessons` пришли 2 урока
- `lessonCount = 2`

Что это доказывает:

- уроки сохраняются вместе с курсом
- каскад `Course -> Lesson` работает
- связь `One-to-Many` настроена правильно

## 6.4 Проверка назначения студента на курс

### Запрос 5. Назначить студента на курс

Если ты только что создал:

- студента `3`
- курс `3`

то выполни:

```http
POST /students/3/courses/3
```

Body не нужен.

Что проверить:

- ответ `200 OK`
- у студента появился курс в списке `courses`
- `enrolledCoursesCount` увеличился

Теперь сразу выполни:

```http
GET /courses/3
```

Что проверить:

- в списке `students` появился этот студент
- `enrolledStudentsCount` увеличился

Что это доказывает:

- связь `Many-to-Many` обновляется с обеих сторон
- бизнес-логика назначения написана правильно

## 6.5 Проверка добавления урока в существующий курс

### Запрос 6. Добавить урок в курс

Endpoint:

```http
POST /courses/3/lessons
```

Body:

```json
{
  "topic": "REST API Design",
  "duration": 95
}
```

Что проверить:

- ответ `201 Created`
- `lessonCount` увеличился
- новый урок появился в списке `lessons`

Что это доказывает:

- добавление дочерней сущности в существующий курс работает
- обе стороны связи `Course <-> Lesson` синхронизируются правильно

## 6.6 Проверка удаления студента

### Запрос 7. Удалить студента

Endpoint:

```http
DELETE /students/3
```

Что проверить:

- ответ `200 OK`
- сообщение `Student deleted successfully`

После этого выполни:

```http
GET /students/3
```

Ожидается:

- `404 Not Found`

Потом выполни:

```http
GET /courses/3
```

Что проверить:

- курс все еще существует
- удаленный студент исчез из `students`
- уроки курса остались

Что это доказывает:

- удаляется студент
- удаляется `StudentProfile`
- очищается join table `student_courses`
- курсы не удаляются

## 7. Проверка негативных сценариев

Эта часть очень важна на защите, потому что показывает зрелость проекта.

### Сценарий 1. Попытка создать студента с уже существующим email

Снова вызови:

```http
POST /students
```

Body:

```json
{
  "firstName": "Duplicate",
  "lastName": "User",
  "email": "amina.suleimen@example.com",
  "profile": {
    "address": "Same Email Street",
    "phone": "+7-700-000-0000",
    "birthDate": "2003-01-01"
  }
}
```

Ожидается:

- `409 Conflict`
- сообщение о том, что студент с таким email уже существует

### Сценарий 2. Невалидный email

```http
POST /students
```

Body:

```json
{
  "firstName": "Bad",
  "lastName": "Email",
  "email": "not-an-email",
  "profile": {
    "address": "Wrong Format Street",
    "phone": "+7-700-111-1111",
    "birthDate": "2004-05-20"
  }
}
```

Ожидается:

- `400 Bad Request`
- поле ошибки для `email`

### Сценарий 3. Пустые или неправильные поля курса

```http
POST /courses
```

Body:

```json
{
  "title": "",
  "credits": -1,
  "lessons": []
}
```

Ожидается:

- `400 Bad Request`
- ошибки по `title` и `credits`

### Сценарий 4. Получение несуществующего студента

```http
GET /students/9999
```

Ожидается:

- `404 Not Found`

### Сценарий 5. Получение несуществующего курса

```http
GET /courses/9999
```

Ожидается:

- `404 Not Found`

### Сценарий 6. Повторное назначение студента на тот же курс

Если студент уже записан на курс, снова выполни:

```http
POST /students/1/courses/2
```

Ожидается:

- `409 Conflict`

Это показывает, что бизнес-логика защищает данные от дубликатов.

## 8. Как проверить базу данных визуально

## 8.1 Через Adminer

Если проект запущен через Docker Compose:

1. Открой `http://localhost:8081`
2. Войди в базу
3. Открой таблицы:
   - `students`
   - `student_profiles`
   - `courses`
   - `lessons`
   - `student_courses`

Что показать преподавателю:

- у каждого студента есть профиль
- у уроков есть `course_id`
- в `student_courses` есть связи многие-ко-многим
- после удаления студента строк в `students` и `student_profiles` меньше, а курс остался

## 8.2 Через H2 Console

Если проект запущен локально:

1. Открой `http://localhost:8080/h2-console`
2. Подключись к `jdbc:h2:mem:umsdb`
3. Выполни запросы:

```sql
SELECT * FROM students;
SELECT * FROM student_profiles;
SELECT * FROM courses;
SELECT * FROM lessons;
SELECT * FROM student_courses;
```

## 9. Что говорить на защите по каждой возможности

Короткие формулировки:

- "Здесь реализована связь One-to-One между Student и StudentProfile."
- "Профиль студента сохраняется каскадно вместе со студентом."
- "Здесь Many-to-Many между студентами и курсами через таблицу student_courses."
- "При назначении студента на курс я обновляю обе стороны связи."
- "Курс содержит список уроков через One-to-Many."
- "Уроки создаются каскадно вместе с курсом."
- "При удалении студента курс не удаляется, удаляется только профиль и записи в связующей таблице."
- "Я использовал DTO, чтобы не отдавать entity напрямую и избежать рекурсии в JSON."
- "Ошибки обрабатываются централизованно через RestControllerAdvice."
- "Для более красивой демонстрации я добавил Swagger, seed data и Docker Compose."

## 10. Идеальный порядок показа на защите

Если времени мало, используй именно этот порядок:

1. Показать `docker compose up --build`.
2. Открыть Swagger.
3. Показать `GET /students/1`.
4. Показать `GET /courses/2`.
5. Создать нового студента.
6. Создать новый курс с уроками.
7. Назначить студента на курс.
8. Добавить урок в курс.
9. Удалить студента.
10. Открыть Adminer и показать таблицы.
11. Показать один негативный кейс с `409` или `400`.

## 11. Минимальный набор запросов, если преподаватель торопится

Если нужно уложиться очень быстро, достаточно показать:

1. `GET /students/1`
2. `GET /courses/2`
3. `POST /students`
4. `POST /courses`
5. `POST /students/{studentId}/courses/{courseId}`
6. `POST /courses/{courseId}/lessons`
7. `DELETE /students/{id}`

Этого уже достаточно, чтобы покрыть все основные связи и бизнес-правила.

## 12. Что проверить перед самой сдачей

Перед показом обязательно проверь:

1. Проект стартует без ошибок.
2. Swagger открывается.
3. Seed-данные загружаются.
4. Все 7 основных запросов работают.
5. Хотя бы один `400`, один `404` и один `409` действительно возвращаются.
6. В базе видны таблицы и связи.
7. После удаления студента курс не удаляется.

## 13. Самая короткая команда для полного demo

Для чистого и красивого показа:

```bash
docker compose down -v
docker compose up --build
```

Потом открыть:

- `http://localhost:8080/swagger-ui.html`
- `http://localhost:8081`

