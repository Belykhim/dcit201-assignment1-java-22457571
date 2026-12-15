// Name: Abel Amissah
// Student ID: 22457571
// Question: 3 (Polymorphism)

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static void describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            System.out.printf("%s worked %.1f hours.%n", h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            System.out.printf("%s made GHS %.2f in sales.%n", c.getName(), c.getSalesTotal());
        } else {
            System.out.printf("%s is on a fixed amount.%n", e.getName());
        }
    }
}