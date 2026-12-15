// Name: Abel Amissah
// Student ID: 22457571
// Question: 4 (Abstraction)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Valid notifications of each type
        service.add(new SmsNotification("0241234567", "DCIT 201 lecture moves to JQB 14 today."));
        service.add(new EmailNotification("abel.amissah@st.ug.edu.gh", "Please submit Assignment 1 on Sakai before the deadline."));
        service.add(new PushNotification("tok_ug_student_9981", "Your mid-semester grades are now available."));

        // Long SMS (> 160 characters -> costs 2 x 0.05 = GHS 0.10)
        String longNotice = "Reminder from the Department of Computer Science: All Level 200 students must complete their course registration and verify their index numbers on the MIS web portal before Friday at 5:00 PM.";
        service.add(new SmsNotification("0559876543", longNotice));

        // Invalid recipient
        service.add(new EmailNotification("invalid-email-address", "This message should fail to send."));

        System.out.println("--- Sending All Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-15 08:00 AM");
    }
}