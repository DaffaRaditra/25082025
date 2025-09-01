public class savingsaccount {

   public double balance;
    public double interestRate;
    public String name;

    public double calcInterest() {
        double interest = balance * interestRate;
        return interest;
    }

    public void deposit(double x) {
        balance += x;
    }

    public void displayStatement() {
        System.out.println("Owner: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Interest earned: " + calcInterest());
    }
}