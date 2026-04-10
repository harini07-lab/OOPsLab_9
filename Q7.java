package Lab9;
class BankAccount {
    private int balance = 600;
    synchronized void deposit(int amount) {
        while (balance > 2000) {
            try {
                wait(); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        balance += amount;
        System.out.println("Father deposits: " + amount + 
                           " | Balance: " + balance);

        notify(); 
    }
    synchronized void withdraw(int amount) {
        while (balance <= 2000) {
            try {
                wait(); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        if (balance - amount >= 0) {
            balance -= amount;
            System.out.println("Son withdraws: " + amount + 
                               " | Balance: " + balance);
        }

        if (balance < 500) {
            notify();
        }
    }
}
class Father extends Thread {
    BankAccount account;
    Father(BankAccount acc) {
        this.account = acc;
    }
    public void run() {
        while (true) {
            int amount = (int)(Math.random() * 200) + 1;
            account.deposit(amount);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {}
        }
    }
}
class Son extends Thread {
    BankAccount account;
    Son(BankAccount acc) {
        this.account = acc;
    }
    public void run() {
        while (true) {
            int amount = (int)(Math.random() * 150) + 1;
            account.withdraw(amount);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {}
        }
    }
}
public class Q7 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        Father f = new Father(acc);
        Son s = new Son(acc);
        f.start();
        s.start();
    }
}
