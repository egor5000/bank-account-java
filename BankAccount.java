import java.time.LocalDateTime;

public class BankAccount {

    private String ownerName;
    private int balance;
    private LocalDateTime openDate;
    private boolean blocked;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openDate = LocalDateTime.now();
        this.blocked = false;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        if (blocked) {
            return false;
        }
        balance = balance + amount;
        return true;
    }

    public boolean withdraw(int amount) {
        if (amount <= 0) {
            return false;
        }
        if (blocked) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        balance = balance - amount;
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        if (amount <= 0) {
            return false;
        }
        if (blocked) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        boolean withdrawn = this.withdraw(amount);
        if (!withdrawn) {
            return false;
        }
        boolean deposited = otherAccount.deposit(amount);
        if (!deposited) {
            this.deposit(amount);
            return false;
        }
        return true;
    }


    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getOpenDate() {
        return openDate;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Иван Иванов");
        BankAccount account2 = new BankAccount("Петр Петров");

        System.out.println("Счет 1 создан для: " + account1.getOwnerName());
        System.out.println("Баланс счета 1: " + account1.getBalance());
        System.out.println("Дата открытия счета 1: " + account1.getOpenDate());
        System.out.println("Счет 1 заблокирован: " + account1.isBlocked());
        System.out.println();

        System.out.println("Пополнение счета 1 на 1000: " + account1.deposit(1000));
        System.out.println("Баланс счета 1: " + account1.getBalance());
        System.out.println();

        System.out.println("Снятие 300 со счета 1: " + account1.withdraw(300));
        System.out.println("Баланс счета 1: " + account1.getBalance());
        System.out.println();

        System.out.println("Снятие 10000 со счета 1 (больше баланса): " + account1.withdraw(10000));
        System.out.println("Баланс счета 1: " + account1.getBalance());
        System.out.println();

        System.out.println("Баланс счета 2 до перевода: " + account2.getBalance());
        System.out.println("Перевод 500 со счета 1 на счет 2: " + account1.transfer(account2, 500));
        System.out.println("Баланс счета 1: " + account1.getBalance());
        System.out.println("Баланс счета 2: " + account2.getBalance());
        System.out.println();

        System.out.println("Перевод 5000 со счета 1 на счет 2 (больше баланса): " + account1.transfer(account2, 5000));
        System.out.println("Баланс счета 1: " + account1.getBalance());
        System.out.println("Баланс счета 2: " + account2.getBalance());
    }
}
