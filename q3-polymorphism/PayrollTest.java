// Name: Abel Amissah
// Student ID: 22457571
// Question: 3 (Polymorphism)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Kofi Mensah", "STF-001", 4500.0);
        staff[1] = new HourlyEmployee("Abena Osei", "STF-002", 25.0, 172.0);
        staff[2] = new CommissionEmployee("Yaw Boateng", "STF-003", 2000.0, 15000.0, 0.08);
        staff[3] = new Intern("Efua Darko", "STF-004");

        System.out.println("--- Staff Payroll Summary ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.printf("%nTotal Monthly Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus Calculations (for Kofi Mensah) ---");
        System.out.printf("Default Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n--- Staff Descriptions ---");
        for (int i = 0; i < staff.length; i++) {
            Payroll.describe(staff[i]);
        }
    }
}