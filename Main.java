import java.util.*;

class Account {
    private String id;
    private String owner;
    private double balance;

    public Account(String id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public String getId() { return id; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > balance) throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
    }
}

class Bank {
    private Map<String, Account> accounts = new HashMap<>();

    public void createAccount(String id, String owner, double balance) {
        if (accounts.containsKey(id)) throw new IllegalArgumentException("Account already exists");
        accounts.put(id, new Account(id, owner, balance));
    }

    public Account getAccount(String id) {
        Account account = accounts.get(id);
        if (account == null) throw new IllegalArgumentException("Account not found");
        return account;
    }

    public void transfer(String fromId, String toId, double amount) {
        Account from = getAccount(fromId);
        Account to = getAccount(toId);
        from.withdraw(amount);
        to.deposit(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.createAccount("1001", "Mamdoh Doghmosh", 500);
        bank.createAccount("1002", "Ahmed Ali", 300);

        bank.getAccount("1001").deposit(200);
        bank.transfer("1001", "1002", 150);

        System.out.println("Account 1001 balance: " + bank.getAccount("1001").getBalance());
        System.out.println("Account 1002 balance: " + bank.getAccount("1002").getBalance());
    }
}
انسخه والصقه بالمحرر، بعدين اضغط COMMIT CHANGES الأخضر، وابعتلي صورة.