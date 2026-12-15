// Name: Abel Amissah
// Student ID: 22457571
// Question: 1 (Encapsulation)

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("--- Setting up Wallets ---");
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Asante", "0509876543", "5678");
        System.out.println(ama);
        System.out.println(kwame);

        System.out.println("\n--- Testing Invalid Phone Number ---");
        try {
            MoMoWallet fake = new MoMoWallet("Kofi Mensah", "233241234567", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error as expected: " + e.getMessage());
        }

        System.out.println("\n--- Testing Deposits ---");
        System.out.println("Deposit GHS 6000 to Ama: " + ama.deposit(6000.0));
        System.out.println("Deposit GHS -100 to Ama: " + ama.deposit(-100.0));

        System.out.println("\n--- Testing Withdrawals ---");
        System.out.println("Withdraw GHS 200 with wrong PIN: " + ama.withdraw(200.0, "0000"));
        System.out.println("Withdraw GHS 1500 with right PIN: " + ama.withdraw(1500.0, "1234"));
        System.out.println("Withdraw GHS 8000 (above balance): " + ama.withdraw(8000.0, "1234"));

        System.out.println("\n--- Testing Transfer & Daily Limit ---");
        System.out.println("Transfer GHS 3000 from Ama to Kwame: " + ama.transfer(kwame, 3000.0, "1234"));
        // Ama has withdrawn 1500 + 3000 = 4500 today. Trying 600 more exceeds the 5000 limit.
        System.out.println("Withdraw GHS 600 (breaks 5000 daily limit): " + ama.withdraw(600.0, "1234"));

        System.out.println("\n--- Testing PIN Change ---");
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("9999", "4321"));
        System.out.println("Change PIN with right old PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw GHS 200 using new PIN: " + ama.withdraw(200.0, "4321"));

        System.out.println("\n--- Final Summary ---");
        System.out.println(ama + " | Total Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Total Transactions: " + kwame.getTransactionCount());
    }
}