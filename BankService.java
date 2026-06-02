import java.util.*;

class BankService {

    static Scanner sc = new Scanner(System.in);

    static void deposit(User user, HashMap<String, User> users) {
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        user.balance += amt;

        FileService.saveUsers(users); // 🔥 MUST SAVE

        System.out.println("Deposited Successfully!");
    }

    static void withdraw(User user, HashMap<String, User> users) {
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        if (amt > user.balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        user.balance -= amt;

        FileService.saveUsers(users); // 🔥 MUST SAVE

        System.out.println("Withdraw Successful!");
    }

    static void transfer(User sender, HashMap<String, User> users) {
        System.out.print("Enter receiver ID: ");
        String receiverId = sc.next();

        if (!users.containsKey(receiverId)) {
            System.out.println("User not found!");
            return;
        }

        if (receiverId.equals(sender.accId)) {
            System.out.println("Cannot transfer to same account!");
            return;
        }

        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        if (amt > sender.balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        User receiver = users.get(receiverId);

        sender.balance -= amt;
        receiver.balance += amt;

        FileService.saveUsers(users); // 🔥 MOST IMPORTANT LINE

        System.out.println("Transfer Successful!");
    }
}