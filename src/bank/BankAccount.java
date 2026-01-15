package bank;

public abstract class BankAccount {
    protected String accountNumber;
    protected String ownerName;
    protected double balance;

    public BankAccount(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    // Méthode commune à tous les comptes bancaires
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        balance += amount;
        System.out.printf("Dépôt de %.2f€ effectué. Nouveau solde: %.2f€%n", amount, balance);
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void displayAccountInfo() {
        System.out.println("=================================");
        System.out.println("Numéro de compte: " + accountNumber);
        System.out.println("Titulaire: " + ownerName);
        System.out.printf("Solde: %.2f€%n", balance);
        System.out.println("Type: " + this.getClass().getSimpleName());
        System.out.println("=================================");
    }
}
