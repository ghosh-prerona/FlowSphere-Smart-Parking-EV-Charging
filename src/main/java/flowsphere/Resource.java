package flowsphere;

public abstract class Resource {
    private final String resourceId;
    private boolean isAvailable;

    public Resource(String resourceId) {
        this.resourceId = resourceId;
        this.isAvailable = true;
    }
    public String getResourceId() { return resourceId; }
    public synchronized boolean isAvailable() { return isAvailable; }
    public synchronized void setAvailable(boolean available) { this.isAvailable = available; }
    public abstract String getResourceTypeDescription();
}
