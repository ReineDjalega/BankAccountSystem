import bank.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║  SYSTÈME DE GESTION DE COMPTES BANCAIRES      ║");
        System.out.println("║  Respect du Principe de Substitution Liskov   ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");

        // Création des comptes
        CurrentAccount currentAccount = new CurrentAccount("CC-001", "Alice Dupont", 1000.0, 500.0);
        SavingsAccount savingsAccount = new SavingsAccount("SA-001", "Bob Martin", 5000.0, 2.5);

        // Test du compte courant
        System.out.println("\n>>> TEST COMPTE COURANT <<<\n");
        currentAccount.displayAccountInfo();
        currentAccount.deposit(500.0);
        currentAccount.withdraw(300.0);
        currentAccount.withdraw(1500.0); // Test découvert
        currentAccount.displayAccountInfo();

        // Test du compte d'épargne
        System.out.println("\n>>> TEST COMPTE D'ÉPARGNE <<<\n");
        savingsAccount.displayAccountInfo();
        savingsAccount.deposit(1000.0);
        savingsAccount.applyInterest();
        savingsAccount.displayAccountInfo();

        // Démonstration du respect du LSP
        System.out.println("\n>>> DÉMONSTRATION LSP <<<\n");
        demonstrateLSP();

        // Test avec une liste polymorphique (tous peuvent déposer)
        System.out.println("\n>>> TEST POLYMORPHISME - DÉPÔTS <<<\n");
        List<BankAccount> accounts = new ArrayList<>();
        accounts.add(currentAccount);
        accounts.add(savingsAccount);

        for (BankAccount account : accounts) {
            System.out.println("Dépôt de 100€ sur le compte " + account.getAccountNumber());
            account.deposit(100.0);
        }

        // Test avec seulement les comptes qui permettent les retraits
        System.out.println("\n>>> TEST - RETRAITS (seulement CurrentAccount) <<<\n");
        List<Withdrawable> withdrawableAccounts = new ArrayList<>();
        withdrawableAccounts.add(currentAccount);
        // savingsAccount ne peut PAS être ajouté car il n'implémente pas Withdrawable!

        for (Withdrawable account : withdrawableAccounts) {
            System.out.println("Retrait de 50€");
            account.withdraw(50.0);
        }

        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║  FIN DU PROGRAMME                              ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }

    private static void demonstrateLSP() {
        System.out.println("Le LSP est respecté car:");
        System.out.println("1. SavingsAccount n'hérite PAS de la méthode withdraw()");
        System.out.println("2. On ne peut PAS appeler withdraw() sur un SavingsAccount");
        System.out.println("3. Seul CurrentAccount implémente Withdrawable");
        System.out.println("4. Aucune exception n'est lancée pour un comportement non supporté\n");

        // Ceci compile et fonctionne
        BankAccount account1 = new CurrentAccount("CC-002", "Test", 1000.0, 0);
        account1.deposit(100); // OK - BankAccount a deposit()

        // Ceci NE COMPILE PAS (c'est voulu!)
        // account1.withdraw(50); // ERREUR: BankAccount n'a pas withdraw()

        // Pour retirer, il faut utiliser le type Withdrawable ou CurrentAccount
        if (account1 instanceof Withdrawable) {
            ((Withdrawable) account1).withdraw(50);
            System.out.println("✓ Retrait effectué car le compte implémente Withdrawable\n");
        }

        BankAccount account2 = new SavingsAccount("SA-002", "Test", 1000.0, 2.0);
        account2.deposit(100); // OK

        // Ceci ne compile pas non plus
        // account2.withdraw(50); // ERREUR: BankAccount n'a pas withdraw()

        // Et cette vérification échoue (comportement attendu)
        if (account2 instanceof Withdrawable) {
            ((Withdrawable) account2).withdraw(50);
        } else {
            System.out.println("✓ Le SavingsAccount n'implémente pas Withdrawable");
            System.out.println("  Impossible de faire un retrait - LSP respecté!\n");
        }
    }
}