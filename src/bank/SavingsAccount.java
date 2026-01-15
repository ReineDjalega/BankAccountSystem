package bank;

public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String ownerName, double initialBalance, double interestRate) {
        super(accountNumber, ownerName, initialBalance);
        this.interestRate = interestRate;
    }

    // Méthode spécifique au compte d'épargne
    public void applyInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.printf("Intérêts appliqués: %.2f€ (taux: %.2f%%). Nouveau solde: %.2f€%n",
                interest, interestRate, balance);
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.printf("Taux d'intérêt: %.2f%%%n", interestRate);
        System.out.println("=================================");
    }
}