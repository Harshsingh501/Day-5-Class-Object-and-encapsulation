class BankAccount {

   
    private double balance;

   
    public double getBalance() {
        return balance;
    }

   
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }
}


public class BankApp {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        acc.deposit(1000);
        acc.withdraw(300);

        acc.withdraw(1000); 
        acc.deposit(-50);   
        System.out.println("Final Balance: " + acc.getBalance());
    }
}
