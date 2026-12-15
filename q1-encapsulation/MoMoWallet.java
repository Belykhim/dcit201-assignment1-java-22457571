// Name: Abel Amissah
// Student ID: 22457571
// Question: 1 (Encapsulation)

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Invalid phone number. It must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("Invalid PIN. It must be exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    private boolean isValidPhone(String phone) {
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

    private boolean isValidPin(String code) {
        if (code == null || code.length() != 4) {
            return false;
        }
        for (int i = 0; i < code.length(); i++) {
            if (!Character.isDigit(code.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!this.pin.equals(enteredPin)) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }
        if ((withdrawnToday + amount) > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String enteredPin) {
        if (to == null || to == this) {
            return false;
        }

        if (withdraw(amount, enteredPin)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (this.pin.equals(oldPin) && isValidPin(newPin)) {
            this.pin = newPin;
            return true;
        }
        return false;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        String firstThree = phoneNumber.substring(0, 3);
        String lastThree = phoneNumber.substring(7, 10);
        return firstThree + "****" + lastThree;
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}