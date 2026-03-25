class BankAccount {
   private String accountNumber;
   private double balance;


    public BankAccount(String accNum, double initialBalance) {
       this.accountNumber = accNum;
       this.balance = initialBalance;
   }


   public double getBalance() {
       return balance;
   }


   public void deposit(double amount) {
       if (amount < 0){
           System.out.println("Error: Invalid amount.");
       }
       balance += amount;
       System.out.println("Your account has been credited with BDT " + amount);
       System.out.println("Current balance " + balance);
   }


   public void withdraw(double amount) {
       if (amount < 0){
           System.out.println("Error: Invalid amount.");
       }
       else if (balance - amount < 0) {
           System.out.println("Error: Insufficient balance.");
       } else {
           balance -= amount;
           System.out.println("BDT " + amount + " withdrawn from ATM XX1234 ");
       }
   }


 
   public void displayAccountInfo() {
       System.out.println("Account: " + accountNumber + " | Balance: " + balance);
   }


   public static void main(String[] args) {
       BankAccount myAcc = new BankAccount("DE890234567", 500.0);
       myAcc.deposit(200.0);
       myAcc.withdraw(100.0);
       myAcc.withdraw(800.0);
       myAcc.withdraw(-100.0);
       myAcc.withdraw(-800.0);
       myAcc.displayAccountInfo();
   }
}
