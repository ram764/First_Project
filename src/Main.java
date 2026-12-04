
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        Account acc1 = new Account(1001, "Rahul", 5000);
        SavingsAccount acc2 = new SavingsAccount(1002, "Priya", 10000, 5.0);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        acc1.deposit(2000);
        acc2.addInterest();

        System.out.println("Just trying for branching sake");

        System.out.println("\n=== B accounts are the Accounts ===");
        System.out.println("Adding extra comment");
         System.out.println("Adding second extra comment");
         System.out.println("Adding Third extra comment");
        System.out.println("Adding Fifth-sixth extra comment");

        System.out.println("Making second change");
        bank.showAllAccounts();
    }
}
