package flowsphere;

public class CarRequest extends Request {
    public CarRequest(String id, int priority, int deadline) {
        super(id, VehicleType.REGULAR_CAR, priority, deadline);
    }
    @Override public int estimateServiceTime() { return 2500; }
}
