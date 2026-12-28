public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String registrationNumber, 
    double baseFare, boolean airConditioned){
        super(registrationNumber,4, baseFare);
     
        this.airConditioned = airConditioned;
}
@Override
public double calculateFare(double km){
    
    double fare = baseFare + (1.50 * km);
    if (airConditioned) {
         fare *= 1.20;
    }
    return fare;
}

@Override
public String getDetails(){
     return super.getDetails() + "| Air-Conditioning:  " + (airConditioned?  "Yes" : "No");
}

}
