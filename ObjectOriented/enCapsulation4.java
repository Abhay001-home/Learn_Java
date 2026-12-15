public class enCapsulation4 {
    public static void main(String[] args) {
        Account acc = new Account(1000);
        acc.deposit(500); // Valid: balance becomes 1500
        acc.deposit(-200); // Blocked by validation rule inside deposit()
        System.out.println(acc.getBalance()); // Prints: 1500
    }
}

// Encapsulation Hide internal state and control how it changes private fields+public getters/setters

class Account {
    private int balance;

    public Account(int initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public int getBalance() {
        return balance;
    }
}