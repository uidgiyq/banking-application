import java.util.ArrayList;
import java.util.Random;

public class Bank {
    private ArrayList<Account> accounts;
    private Random random;

    public Bank() {
        accounts = new ArrayList<>();
        random = new Random();
    }

    public void createAccount(String name, int pin) {
        int accNo = 100000 + random.nextInt(900000);
        Account acc = new Account(accNo, name, pin);
        accounts.add(acc);
        System.out.println(" Account created successfully!");
        System.out.println("Your Account Number: " + accNo);
    }

    public Account authenticate(int accNo, int pin) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo && acc.verifyPin(pin)) {
                return acc;
            }
        }
        return null;
    }
}