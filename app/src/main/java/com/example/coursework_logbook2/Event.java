package com.example.coursework_logbook2;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Event {
    public enum EventType {
        CONFERENCE("Conference"),
        WORKSHOP("Workshop"),
        SEMINAR("Seminar"),
        SOCIAL("Social"),
        OTHER("Other");
        private String label;

        EventType(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }
        private int id;
        private static int idCount = 1;
        private String name;
        private String date;
        private String location;
        private String organiser;
        private EventType type;
        public Event(String name, String date, String location, String organiser, EventType type) {
            this.id = idCount++;
            this.name = name;
            this.date = date;
            this.location = location;
            this.organiser = organiser;
            this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    public String getOrganiser() {
        return organiser;
    }

    public EventType getType() {
        return type;
    }
    public static Event validateAndCreate(
            String name,
            String date,
            String location,
            String organiser,
            EventType type
    ) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Event name is required.");
        }
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Event date is required (YYYY-MM-DD).");
        }
        try {
            LocalDate.parse(date.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Event date must follow YYYY-MM-DD format.");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Event location is required.");
        }
        if (organiser == null || organiser.trim().isEmpty()) {
            throw new IllegalArgumentException("Event organiser is required.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Missing type in method calling.");
        }

        return new Event(name.trim(), date.trim(), location.trim(), organiser.trim(), type);
    }

    public String toDisplayString() {
        return name + " [" + type.getLabel() + "]\n"
                + "Date: " + date + " | Location: " + location + "\n"
                + "Organiser: " + organiser;
    }
}
