package flowsphere;

public enum VehicleType {
    REGULAR_CAR(1.0),
    ELECTRIC_VEHICLE(1.5),
    DELIVERY_VAN(2.0);

    private final double serviceWeight;

    VehicleType(double serviceWeight) { this.serviceWeight = serviceWeight; }

    public double getServiceWeight() { return serviceWeight; }
}
