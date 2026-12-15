// Name: Abel Amissah
// Student ID: 22457571
// Question: 2 (Inheritance)

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        String wifiStatus = hasWifi ? "Yes" : "No";
        return super.getDetails() + " | Wi-Fi: " + wifiStatus;
    }
}