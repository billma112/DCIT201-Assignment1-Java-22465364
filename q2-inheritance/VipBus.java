public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber, 
    double baseFare, int capacity, String company, boolean hasWifi){
        super(registrationNumber,baseFare, capacity, company);
     
        this.hasWifi = hasWifi;
}
@Override
public double calculateFare(double km){
   return super.calculateFare(km)*1.50;
}

@Override
public String getDetails(){
     return super.getDetails() + " | Wifi Available: " +  (hasWifi?  "Yes" : "No");

}
}