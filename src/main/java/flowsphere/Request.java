package flowsphere;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Request implements Comparable<Request> {
    private final String requestId;
    private final VehicleType vehicleType;
    private int priority; // Higher = higher priority
    private final LocalDateTime arrivalTime;
    private final int deadlineSeconds;

    public Request(String requestId, VehicleType vehicleType, int priority, int deadlineSeconds) {
        this.requestId = requestId;
        this.vehicleType = vehicleType;
        this.priority = priority;
        this.arrivalTime = LocalDateTime.now();
        this.deadlineSeconds = deadlineSeconds;
    }

    public String getRequestId() { return requestId; }
    public VehicleType getVehicleType() { return vehicleType; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public int getDeadlineSeconds() { return deadlineSeconds; }
    public abstract int estimateServiceTime();

    @Override
    public int compareTo(Request other) {
        int cmp = Integer.compare(other.priority, this.priority);
        if (cmp == 0) return this.arrivalTime.compareTo(other.arrivalTime);
        return cmp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Request)) return false;
        Request request = (Request) o;
        return requestId.equals(request.requestId);
    }

    @Override
    public int hashCode() { return Objects.hash(requestId); }

    @Override
    public String toString() {
        return String.format("[%s | %s | Pri:%d | Deadline:%ds]", requestId, vehicleType, priority, deadlineSeconds);
    }
}
