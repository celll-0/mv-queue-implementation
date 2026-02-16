package com.cello;

import java.time.Instant;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Notification {
    private String id;
    private String service;
    private String provider;
    private String type;
    private Instant timestamp;
    private String priority;
    private String title;
    private String message;
    public final boolean actionable;

    public Notification(String id, String service, String provider, String type, String timestamp,
                       String priority, String title, String message, boolean actionable) {
        super();
        this.id = id;
        this.service = service;
        this.provider = provider;
        this.type = type;
        this.timestamp = Instant.parse(timestamp);
        this.priority = priority;
        this.title = title;
        this.message = message;
        this.actionable = actionable;
    }

    public String getMessage() {
        return message;
    }

    public String getId() {
        return id;
    }

    public String getService() {
        return service;
    }

    public String getProvider() {
        return provider;
    }

    public String getType() {
        return type;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getPriority() {
        return priority;
    }

    public String getTitle() {
        return title;
    }

    public String asText(boolean rich) {
        String[] lines = {
                "Provider: " + provider,
                "Timestamp: " + timestamp.toString(),
                "Title: " + title,
                "Message: " + message,
                "___\n"
        };

        if (rich) {
            lines = Arrays.copyOf(lines, lines.length + 3);
            lines[lines.length - 3] = "Service: " + service;
            lines[lines.length - 2] = "Type: " + type;
            lines[lines.length - 1] = "Priority: " + priority;
        }

        return Arrays.stream(lines)
                .map((line) -> "----|  " + line)
                .collect(Collectors.joining("\n"));
    }
}
