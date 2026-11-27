package kz.iitu.registration.model;

public class EventInfo {

    private int id;
    private String title;
    private String location;

    // Empty constructor is needed so Spring (Jackson) can create
    // an EventInfo object from the JSON in the request body.
    public EventInfo() {
    }

    public EventInfo(int id, String title, String location) {
        this.id = id;
        this.title = title;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
