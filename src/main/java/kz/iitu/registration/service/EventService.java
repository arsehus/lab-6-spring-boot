package kz.iitu.registration.service;

import kz.iitu.registration.model.EventInfo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventService {

    // Data is stored in memory, so it disappears when the app restarts.
    private final List<EventInfo> events = new ArrayList<>();

    // Separate counter: IDs are never reused, even after a delete.
    // It starts above the largest sample ID (3).
    private int nextId = 4;

    public EventService() {
        events.add(new EventInfo(1, "Web Design Workshop", "Room 101"));
        events.add(new EventInfo(2, "JavaScript Quiz", "Room 203"));
        events.add(new EventInfo(3, "IT Career Talk", "Main Hall"));
    }

    // From Lab 6: used by GET /api/hello
    public String getWelcomeMessage() {
        return "Welcome to the Event Registration API";
    }

    // Returns all events. If title or location is given, keeps only events
    // that contain that text (ignoring case). Both filters work together.
    public List<EventInfo> getEvents(String title, String location) {
        List<EventInfo> result = new ArrayList<>();

        for (EventInfo event : events) {
            boolean titleMatches = title == null || title.isBlank()
                    || event.getTitle().toLowerCase().contains(title.toLowerCase());
            boolean locationMatches = location == null || location.isBlank()
                    || event.getLocation().toLowerCase().contains(location.toLowerCase());

            if (titleMatches && locationMatches) {
                result.add(event);
            }
        }
        return result;
    }

    // Returns the event with this id, or null if there is no such event.
    public EventInfo getEventById(int id) {
        for (EventInfo event : events) {
            if (event.getId() == id) {
                return event;
            }
        }
        return null;
    }

    // The server chooses the ID, the client cannot.
    public EventInfo createEvent(String title, String location) {
        EventInfo event = new EventInfo(nextId, title.trim(), location.trim());
        nextId++;
        events.add(event);
        return event;
    }

    // Replaces title and location, the ID stays the same.
    // Returns null if the event does not exist (nothing is created).
    public EventInfo updateEvent(int id, String title, String location) {
        EventInfo event = getEventById(id);
        if (event == null) {
            return null;
        }
        event.setTitle(title.trim());
        event.setLocation(location.trim());
        return event;
    }

    // Returns true if the event was found and removed.
    public boolean deleteEvent(int id) {
        EventInfo event = getEventById(id);
        if (event == null) {
            return false;
        }
        events.remove(event);
        return true;
    }
}
