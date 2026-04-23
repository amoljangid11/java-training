class BankAccount {
    private int balance = 1000; // Encapsulation

    synchronized void withdraw(int amount) {
        if(balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class UserThread extends Thread {
    BankAccount acc;

    UserThread(BankAccount acc) {
        this.acc = acc; 
    }

    public void run() {
        acc.withdraw(500);
    }
}

public class BankingApp {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();

        UserThread t1 = new UserThread(acc);
        UserThread t2 = new UserThread(acc);

        t1.start(); // We are starting the threads at here
        t2.start();
    }
}

