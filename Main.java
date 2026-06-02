import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static HashMap<String, User> users = new HashMap<>();

    public static void main(String[] args) {

        users = FileService.loadUsers();

        while (true) {
            System.out.println("\n===== BANK SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    AuthService.register(users);
                    break;

                case 2:
                    User user = AuthService.login(users);

                    if (user != null) {
                        MenuService.userMenu(user, users); // 🔥 IMPORTANT
                    }
                    break;

                case 3:
                    FileService.saveUsers(users);
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}