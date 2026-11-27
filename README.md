# Event Registration API (Lab 7)

Spring Boot REST API for events. It supports create, read, update, delete and search.
Data is stored in memory (an `ArrayList`), so all changes disappear when the app restarts.

## How to run

1. Open the project in IntelliJ IDEA (JDK 17 or newer).
2. Run `EventRegistrationApplication`, or in a terminal:
   - Windows: `gradlew.bat bootRun`
   - Linux / macOS: `./gradlew bootRun`
3. The API is available at `http://localhost:8080`.

## Project structure

- `model/EventInfo` - event data: `id`, `title`, `location` (a class with setters now, it was a record in Lab 6)
- `service/EventService` - holds the in-memory list and all operations on it
- `controller/RegistrationController` - handles HTTP requests and calls the service

## Endpoints

| Request | Description | Status codes |
| --- | --- | --- |
| `GET /api/hello` | Welcome message (from Lab 6) | 200 |
| `GET /api/info` | Application name, course, semester from `application.properties` (from Lab 6) | 200 |
| `GET /api/events` | All events. Optional `?title=` filter (ignores case) | 200 |
| `GET /api/events/{id}` | One event by ID | 200, 404 |
| `POST /api/events` | Create an event, the server assigns the ID | 201, 400 |
| `PUT /api/events/{id}` | Replace title and location of an event | 200, 400, 404 |
| `DELETE /api/events/{id}` | Delete an event | 204, 404 |

Optional: `GET /api/events?title=quiz&location=203` uses both filters together.

Rules:
- The ID is always assigned by the server and is never reused during one run.
- `title` and `location` must not be missing or blank, otherwise the response is `400` and nothing changes.

## Example JSON body (POST and PUT)

```json
{
  "title": "Web Design Workshop",
  "location": "Room 101"
}
```

## Sample data at start

| id | title | location |
| --- | --- | --- |
| 1 | Web Design Workshop | Room 101 |
| 2 | JavaScript Quiz | Room 203 |
| 3 | IT Career Talk | Main Hall |

Ready-made requests for IntelliJ HTTP Client are in `requests.http`.
