public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle");
        vehicles[1] = new Taxi("GT-5678-23", 5.0, true);
        vehicles[2] = new IntercityBus("AS-4321-22", 50, 20.0, "STC");
        vehicles[3] = new VipBus("GW-9999-24", 30, 20.0, "VIP", true);

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.println("Fare: " + vehicles[i].calculateFare(20));
        }
    }
}