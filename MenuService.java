import java.util.HashMap;
import java.util.Scanner;

class MenuService {

    static Scanner sc = new Scanner(System.in);
static void userMenu(User user, HashMap<String, User> users) {
    while (true) {
        System.out.println("\n1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Logout");

        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.println("Balance: " + user.balance);
                break;
            case 2:
                BankService.deposit(user, users); 
                break;
            case 3:
                BankService.withdraw(user, users); 
                break;
            case 4:
                BankService.transfer(user, users); 
                break;
            case 5:
                return;
        }
    }
}
    }
