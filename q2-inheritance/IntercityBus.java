public class IntercityBus extends Vehicle{
    private String company;

    public IntercityBus(String registrationNumber, 
    double baseFare, int capacity, String company){
        super(registrationNumber,capacity, baseFare);
     
        this.company = company;
}
public String getCompany(){
    return company;
}
@Override
public String getDetails(){
     return super.getDetails() + " | Company Name: " + company;
}
}
