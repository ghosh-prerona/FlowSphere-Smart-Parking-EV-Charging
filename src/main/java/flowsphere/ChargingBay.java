package flowsphere;

public class ChargingBay extends Resource {
    private final int powerKw;
    public ChargingBay(String id, int powerKw) { super(id); this.powerKw = powerKw; }
    public int getPowerKw() { return powerKw; }
    @Override public String getResourceTypeDescription() { return "EV Fast Charger (" + powerKw + " kW)"; }
}
