// Name: Abel Amissah
// Student ID: 22457571
// Question: 4 (Abstraction)

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        if (phone == null || phone.length() != 10 || phone.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        if (length == 0) {
            return 0.05;
        }
        int chunks = (int) Math.ceil(length / 160.0);
        return chunks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
