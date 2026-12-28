/*
Name: Kian Obey
Student ID : 22465364
Question : 3
 */
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;
    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked){
super( name, staffId, 0.0);
this.hourlyRate = hourlyRate;
this.hoursWorked = hoursWorked;
    }
    public int getHoursWorked(){
        return hoursWorked;
    }
@Override
public double calculatePay(){
    if(hoursWorked <=160){
    return hoursWorked * hourlyRate;
}
return (160 * hourlyRate) + ((hoursWorked - 160) * hourlyRate * 1.5);
}
@Override
public String getRole(){
    return "Hourly";

}


}
