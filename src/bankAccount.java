public class bankAccount {
   double accountNumber;
   double balance;


    bankAccount(double  accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public double deposit(double amount){
        balance = balance + amount;
         return balance;
    }
    public double withdraw(double amount){
        balance = balance - amount;
        return balance;
    }
    void displayBalance(){
        System.out.println("accountNumber :" + accountNumber);
        System.out.println("balance :" + balance);


    }

public static void main(String[] args) {
    bankAccount B1 = new bankAccount(145684364, 3243);
    B1.deposit(500);
    B1.withdraw(200);

    System.out.println("Après dépôt et retrait :");
    B1.displayBalance();
}
}