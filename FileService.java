import java.io.*;
import java.util.*;

class FileService {

    static final String FILE_NAME = "users.txt";

    // Load file → HashMap
    static HashMap<String, User> loadUsers() {
        HashMap<String, User> users = new HashMap<>();

        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return users;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                User user = new User(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                );
                users.put(data[0], user);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error loading users: " + e);
        }

        return users;
    }

   
    static void saveUsers(HashMap<String, User> users) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (User u : users.values()) {
                bw.write(u.accId + "," + u.name + "," + u.password + "," + u.balance);
                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {
            System.out.println("Error saving users: " + e);
        }
    }
}