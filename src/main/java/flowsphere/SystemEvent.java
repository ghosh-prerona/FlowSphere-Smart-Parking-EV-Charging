package flowsphere;

import java.time.LocalDateTime;

public final class SystemEvent {
    private final String category;
    private final String message;
    private final LocalDateTime timestamp;

    public SystemEvent(String category, String message) {
        this.category = category;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
    public String getCategory() { return category; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    @Override public String toString() {
        return String.format("[%s] [%s] %s", timestamp.toLocalTime().toString().substring(0, 8), category, message);
    }
}
