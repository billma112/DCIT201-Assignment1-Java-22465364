public class VehicleTest {
    public static void main(String[] args) {
      
        Trotro vehicle1= new Trotro("GA-1245-23", 12, 3.00,"Madina to Oyarifa");
        Taxi vehicle2= new Taxi("GB-2648-24", 20, false);
        IntercityBus vehicle3= new IntercityBus("GT-7691-21", 25, 35,"AllStar");
        VipBus vehicle4= new VipBus("GS-1100-24", 90, 70,"Safe Travels", false);


        Vehicle[] vehicles = {vehicle1,vehicle2,vehicle3,vehicle4};

        for(Vehicle vehicle: vehicles){
            System.out.println(vehicle.getDetails());
            System.out.println(vehicle.calculateFare(20));
        }
    }
}