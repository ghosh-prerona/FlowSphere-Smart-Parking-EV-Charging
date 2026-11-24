package flowsphere;

public class EVRequest extends Request {
    private final int batteryStateOfCharge; // 0 to 100 percent

    public EVRequest(String id, int priority, int deadline, int soc) {
        super(id, VehicleType.ELECTRIC_VEHICLE, priority, deadline);
        if (soc < 0 || soc > 100) throw new IllegalArgumentException("Battery state of charge must be between 0 and 100.");
        this.batteryStateOfCharge = soc;
    }

    public int getBatteryStateOfCharge() { return batteryStateOfCharge; }

    @Override
    public int estimateServiceTime() { return (100 - batteryStateOfCharge) * 40 + 1500; }
}
