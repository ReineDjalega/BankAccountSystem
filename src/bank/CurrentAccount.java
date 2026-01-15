package bank;

public class CurrentAccount extends BankAccount implements Withdrawable {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String ownerName, double initialBalance, double overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }

        if (balance - amount < -overdraftLimit) {
            System.out.printf("Retrait refusé! Dépassement du découvert autorisé (%.2f€)%n", overdraftLimit);
            return;
        }

        balance -= amount;
        System.out.printf("Retrait de %.2f€ effectué. Nouveau solde: %.2f€%n", amount, balance);
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.printf("Découvert autorisé: %.2f€%n", overdraftLimit);
        System.out.println("=================================");
    }
}
