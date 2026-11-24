package flowsphere;

public class DeliveryVanRequest extends Request {
    public DeliveryVanRequest(String id, int priority, int deadline) {
        super(id, VehicleType.DELIVERY_VAN, priority, deadline);
    }
    @Override public int estimateServiceTime() { return 4000; }
}
