import java.util.HashMap;
import java.util.Scanner;

class AuthService {

    static Scanner sc = new Scanner(System.in);

    static void register(HashMap<String, User> users) {
        System.out.print("Enter Account ID: ");
        String accId = sc.next();

        if (users.containsKey(accId)) {
            System.out.println("Account already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        users.put(accId, new User(accId, name, pass, 0));
        System.out.println("Registered Successfully!");
    }

    static User login(HashMap<String, User> users) {
        System.out.print("Enter Account ID: ");
        String accId = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        User user = users.get(accId);

        if (user != null && user.password.equals(pass)) {
            System.out.println("Login Successful!");
            return user;
        } else {
            System.out.println("Invalid Credentials!");
            return null;
        }
    }
}