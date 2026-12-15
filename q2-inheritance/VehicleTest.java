// Name: Abel Amissah
// Student ID: 22457571
// Question: 2 (Inheritance)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = new Vehicle[4];
        fleet[0] = new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle");
        fleet[1] = new Taxi("GW-5678-23", 10.00, true);
        fleet[2] = new IntercityBus("GT-9012-22", 45, 30.00, "STC");
        fleet[3] = new VipBus("GE-3456-25", 32, 40.00, "VIP Jeoun", true);

        double tripDistance = 20.0;

        System.out.println("--- Transport Fares for a 20 km Trip ---");
        for (int i = 0; i < fleet.length; i++) {
            Vehicle v = fleet[i];
            System.out.println(v.getDetails());
            System.out.printf("20 km Fare: GHS %.2f%n%n", v.calculateFare(tripDistance));
        }
    }
}