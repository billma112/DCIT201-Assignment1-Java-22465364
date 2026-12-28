public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama", "ST001", 5000.0),
            new HourlyEmployee("Kojo", "ST002", 20.0, 170),
            new CommissionEmployee("Abena", "ST003", 3000.0, 20000.0, 0.05),
            new Intern("Yaw", "ST004")
        };

        System.out.println("EMPLOYEE PAYROLL");

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println(Payroll.describe(e));
            System.out.println();
        }

        System.out.println("Total Payroll: GHS " + Payroll.totalPayroll(staff));

        System.out.println("10% Bonus: GHS " + Payroll.calculateBonus(staff[0]));

        System.out.println("15% Bonus: GHS " + Payroll.calculateBonus(staff[0], 15));
    }
}

