import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added successfully!");
    }

    public void showAllAccounts() {
        for (Account acc : accounts) {
            acc.display();
        }
    }
}