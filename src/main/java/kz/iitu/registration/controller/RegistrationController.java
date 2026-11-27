package kz.iitu.registration.controller;

import kz.iitu.registration.model.EventInfo;
import kz.iitu.registration.service.EventService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RegistrationController {

    private final EventService eventService;
    private final String applicationName;
    private final String course;
    private final String semester;

    // Constructor injection: Spring gives the controller the EventService bean.
    // Values from application.properties come through @Value (as in Lab 6).
    public RegistrationController(EventService eventService,
                                  @Value("${spring.application.name}") String applicationName,
                                  @Value("${app.course}") String course,
                                  @Value("${app.semester}") String semester) {
        this.eventService = eventService;
        this.applicationName = applicationName;
        this.course = course;
        this.semester = semester;
    }

    // ---------- Lab 6 endpoints (kept) ----------

    // GET /api/hello
    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", eventService.getWelcomeMessage());
    }

    // GET /api/info
    @GetMapping("/info")
    public Map<String, String> info() {
        Map<String, String> result = new LinkedHashMap<>();
        result.put("application", applicationName);
        result.put("course", course);
        result.put("semester", semester);
        return result;
    }

    // ---------- Lab 7 endpoints ----------

    // GET /api/events, GET /api/events?title=quiz, GET /api/events?title=quiz&location=203
    @GetMapping("/events")
    public List<EventInfo> getEvents(
            @RequestParam(name = "title", required = false) String title,
            @RequestParam(name = "location", required = false) String location) {
        return eventService.getEvents(title, location);
    }

    // GET /api/events/1
    @GetMapping("/events/{id}")
    public ResponseEntity<EventInfo> getEventById(@PathVariable("id") int id) {
        EventInfo event = eventService.getEventById(id);
        if (event == null) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(event); // 200
    }

    // POST /api/events  with JSON body
    @PostMapping("/events")
    public ResponseEntity<EventInfo> createEvent(@RequestBody EventInfo request) {
        if (!isValid(request)) {
            return ResponseEntity.badRequest().build(); // 400
        }
        EventInfo created = eventService.createEvent(request.getTitle(), request.getLocation());
        return ResponseEntity.status(HttpStatus.CREATED).body(created); // 201
    }

    // PUT /api/events/4  with JSON body
    @PutMapping("/events/{id}")
    public ResponseEntity<EventInfo> updateEvent(
            @PathVariable("id") int id,
            @RequestBody EventInfo request) {
        if (!isValid(request)) {
            return ResponseEntity.badRequest().build(); // 400
        }
        EventInfo updated = eventService.updateEvent(id, request.getTitle(), request.getLocation());
        if (updated == null) {
            return ResponseEntity.notFound().build(); // 404, no new event is created
        }
        return ResponseEntity.ok(updated); // 200
    }

    // DELETE /api/events/4
    @DeleteMapping("/events/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable("id") int id) {
        boolean deleted = eventService.deleteEvent(id);
        if (!deleted) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.noContent().build(); // 204, no body
    }

    // Simple input check: title and location must not be missing or blank.
    private boolean isValid(EventInfo event) {
        return event != null
                && event.getTitle() != null && !event.getTitle().isBlank()
                && event.getLocation() != null && !event.getLocation().isBlank();
    }
}
